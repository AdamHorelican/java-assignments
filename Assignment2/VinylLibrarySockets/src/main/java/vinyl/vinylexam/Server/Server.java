package vinyl.vinylexam.Server;

import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.Model.VinylLibrary;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server
{
  public static void main(String[] args)
  {
    VinylLibrary library = new VinylLibrary();
    library.addVinyl(new Vinyl("Dark Side of the Moon", "Pink Floyd", 1973));
    library.addVinyl(new Vinyl("Rumours", "Fleetwood Mac", 1977));
    library.addVinyl(new Vinyl("Thriller", "Michael Jackson", 1982));
    library.addVinyl(new Vinyl("Abbey Road", "The Beatles", 1969));
    library.addVinyl(new Vinyl("Led Zeppelin IV", "Led Zeppelin", 1971));
    library.addVinyl(new Vinyl("Born to Run", "Bruce Springsteen", 1975));
    library.addVinyl(new Vinyl("Purple Rain", "Prince", 1984));
    library.addVinyl(new Vinyl("Nevermind", "Nirvana", 1991));

    ConnectionPool connectionPool = new ConnectionPool();

    try {
      ServerSocket serverSocket = new ServerSocket(2910);
      System.out.println("Server started on port 2910.");

      while (true){
        Socket socket = serverSocket.accept();
        System.out.println("Client connected: " + socket.getInetAddress());

        ServerConnection serverConnection = new ServerConnection(socket, library, connectionPool);
        connectionPool.add(serverConnection);
        new Thread(serverConnection).start();
      }
    }
    catch (IOException e){
      throw new RuntimeException(e);
    }
    }
}
