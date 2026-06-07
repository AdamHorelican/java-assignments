package vinyl.vinylexam.Server;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.Model.VinylLibrary;

import java.io.*;
import java.net.Socket;
import java.util.List;

public class ServerConnection implements Runnable
{
  private final Socket socket;
  private final VinylLibrary library;
  private final ConnectionPool connectionPool;
  private final BufferedReader in;
  private final PrintWriter out;
  private final Gson gson = new Gson();
  private final String clientIp;

  public ServerConnection(Socket socket, VinylLibrary library, ConnectionPool connectionPool) throws IOException
  {
    this.socket = socket;
    this.library = library;
    this.connectionPool = connectionPool;
    this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    this.out = new PrintWriter(socket.getOutputStream(), true);
    this.clientIp = socket.getInetAddress().toString();
  }

  @Override
  public void run()
  {
    try
    {
      Log.getInstance().log(clientIp, "Client connected");
      sendAllVinyls();

      String line;
      while ((line = in.readLine()) != null)
      {
        JsonObject request = gson.fromJson(line, JsonObject.class);
        String action = request.get("action").getAsString();

        switch (action)
        {
          case "borrow" -> handleBorrow(request);
          case "reserve" -> handleReserve(request);
          case "return" -> handleReturn(request);
          case "remove" -> handleRemove(request);
          case "add" -> handleAdd(request);
        }
      }
    }
    catch (IOException e)
    {
      Log.getInstance().log(clientIp, "Client disconnected");
    }
    finally {
      connectionPool.remove(this);
      try { socket.close(); } catch (IOException ignored) {}
    }
  }

  private void sendAllVinyls()
  {
    List<Vinyl> vinyls = library.getVinyls();
    JsonObject response = new JsonObject();
    response.addProperty("type", "allVinyls");
    response.add("vinyls", gson.toJsonTree(vinyls));
    send(response.toString());
    Log.getInstance().log(clientIp, "Sent all vinyls to client");
  }

  private void handleBorrow(JsonObject request)
  {
    String title = request.get("vinylTitle").getAsString();
    int userId = request.get("userId").getAsInt();

    Vinyl vinyl = findVinyl(title);
    if (vinyl == null)
    {
      sendError("Vinyl not found: " + title);
      return;
    }

    String stateBefore = vinyl.getStateName();
    library.borrowVinyl(vinyl, userId);

    if (vinyl.getStateName().equals(stateBefore))
    {
      sendError("Cannot borrow - vinyl is currently: " + stateBefore);
      Log.getInstance().log(clientIp, "FAILED borrow - " + title + " - state: " + stateBefore);
      return;
    }

    Log.getInstance().log(clientIp, "borrow - " + title + " - userId: " + userId);
    broadcastVinylUpdate(vinyl);
  }

  private void handleReserve(JsonObject request)
  {
    String title = request.get("vinylTitle").getAsString();
    int userId = request.get("userId").getAsInt();

    Vinyl vinyl = findVinyl(title);
    if (vinyl == null)
    {
      sendError("Vinyl not found: " + title);
      return;
    }

    String stateBefore = vinyl.getStateName();
    library.reserveVinyl(vinyl, userId);

    if (vinyl.getStateName().equals(stateBefore))
    {
      sendError("Cannot reserve - vinyl is currently: " + stateBefore);
      Log.getInstance().log(clientIp, "FAILED reserve - " + title + " - state: " + stateBefore);
      return;
    }

    Log.getInstance().log(clientIp, "reserve - " + title + " - userId: " + userId);
    broadcastVinylUpdate(vinyl);
  }

  private void handleReturn(JsonObject request)
  {
    String title = request.get("vinylTitle").getAsString();

    Vinyl vinyl = findVinyl(title);
    if (vinyl == null)
    {
      sendError("Vinyl not found: " + title);
      return;
    }

    library.returnVinyl(vinyl);
    Log.getInstance().log(clientIp, "return - " + title);

    if (vinyl.getRemoved())
    {
      JsonObject update = new JsonObject();
      update.addProperty("type", "vinylRemoved");
      update.addProperty("vinylTitle", title);
      connectionPool.broadcast(update.toString());
    }
    else
    {
      broadcastVinylUpdate(vinyl);
    }
  }

  private void handleRemove(JsonObject request)
  {
    String title = request.get("vinylTitle").getAsString();

    Vinyl vinyl = findVinyl(title);
    if (vinyl == null)
    {
      sendError("Vinyl not found: " + title);
      return;
    }

    library.removeVinyl(vinyl);
    Log.getInstance().log(clientIp, "remove - " + title);

    if (vinyl.getRemoved())
    {
      JsonObject update = new JsonObject();
      update.addProperty("type", "vinylRemoved");
      update.addProperty("vinylTitle", title);
      connectionPool.broadcast(update.toString());
    }
    else
    {
      broadcastVinylUpdate(vinyl);
    }
  }

  private void handleAdd(JsonObject request)
  {
    String title = request.get("vinylTitle").getAsString();
    String artist = request.get("artist").getAsString();
    int year = request.get("releaseYear").getAsInt();

    Vinyl vinyl = new Vinyl(title, artist, year);
    library.addVinyl(vinyl);

    Log.getInstance().log(clientIp, "add - " + title + " - " + artist + " - " + year);
    broadcastVinylUpdate(vinyl);
  }

  private void broadcastVinylUpdate(Vinyl vinyl)
  {
    JsonObject update = new JsonObject();
    update.addProperty("type", "vinylUpdate");
    update.add("vinyl", gson.toJsonTree(vinyl));
    connectionPool.broadcast(update.toString());
  }

  private void sendError(String message)
  {
    JsonObject error = new JsonObject();
    error.addProperty("type", "error");
    error.addProperty("message", message);
    send(error.toString());
  }

  private Vinyl findVinyl(String title)
  {
    for (Vinyl vinyl : library.getVinyls())
    {
      if (vinyl.getTitle().equals(title))
      {
        return vinyl;
      }
    }
    return null;
  }

  public void send(String message)
  {
    out.println(message);
  }
}