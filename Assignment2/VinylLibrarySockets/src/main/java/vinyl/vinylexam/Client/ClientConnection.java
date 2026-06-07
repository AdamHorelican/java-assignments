package vinyl.vinylexam.Client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import vinyl.vinylexam.Model.Vinyl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientConnection implements Runnable
{

  private final BufferedReader in;
  private final PrintWriter out;
  private final Gson gson = new Gson();
  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  public ClientConnection(String host, int port) throws IOException
  {
    Socket socket = new Socket(host, port);
    this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    this.out = new PrintWriter(socket.getOutputStream(), true);
  }

  public void addPropertyChangeListener(PropertyChangeListener listner){
    this.support.addPropertyChangeListener(listner);
  }
  @Override public void run()
  {
    try {
      String line;
      while ((line = in.readLine()) != null){
        JsonObject message = gson.fromJson(line, JsonObject.class);
        String type = message.get("type").getAsString();

        switch (type){
          case "allVinyls" -> handleAllVinyls(message);
          case "vinylUpdate" -> handleVinylUpdate(message);
          case "vinylRemoved" -> handleVinylRemoved(message);
          case "error" -> handleError(message);
        }
      }
    }
    catch (IOException e){
      System.out.println("Lost Connection to server");
    }
  }

  private void handleError(JsonObject message)
  {
    String errorMessage = message.get("message").getAsString();
    support.firePropertyChange("error", null, errorMessage);
  }

  private void handleAllVinyls(JsonObject message)
  {
    JsonArray array = message.get("vinyls").getAsJsonArray();
    Vinyl[] vinyls = gson.fromJson(array, Vinyl[].class);
    support.firePropertyChange("allVinyls", null, vinyls);
  }

  private void handleVinylUpdate(JsonObject message)
  {
    JsonObject vinylJson = message.get("vinyl").getAsJsonObject();
    Vinyl vinyl = gson.fromJson(vinylJson, Vinyl.class);
    support.firePropertyChange("vinylUpdate", null, vinyl);
  }

  private void handleVinylRemoved(JsonObject message)
  {
    String title = message.get("vinylTitle").getAsString();
    support.firePropertyChange("vinylRemoved", null, title);
  }

  public void sendBorrow(String vinylTitle, int userId)
  {
    JsonObject request = new JsonObject();
    request.addProperty("action", "borrow");
    request.addProperty("vinylTitle", vinylTitle);
    request.addProperty("userId", userId);
    out.println(request.toString());
  }

  public void sendReserve(String vinylTitle, int userId)
  {
    JsonObject request = new JsonObject();
    request.addProperty("action", "reserve");
    request.addProperty("vinylTitle", vinylTitle);
    request.addProperty("userId", userId);
    out.println(request.toString());
  }

  public void sendReturn(String vinylTitle)
  {
    JsonObject request = new JsonObject();
    request.addProperty("action", "return");
    request.addProperty("vinylTitle", vinylTitle);
    out.println(request.toString());
  }

  public void sendRemove(String vinylTitle)
  {
    JsonObject request = new JsonObject();
    request.addProperty("action", "remove");
    request.addProperty("vinylTitle", vinylTitle);
    out.println(request.toString());
  }

  public void sendAdd(String vinylTitle, String artist, int releaseYear)
  {
    JsonObject request = new JsonObject();
    request.addProperty("action", "add");
    request.addProperty("vinylTitle", vinylTitle);
    request.addProperty("artist", artist);
    request.addProperty("releaseYear", releaseYear);
    out.println(request.toString());
  }
}
