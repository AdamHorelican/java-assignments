package vinyl.vinylexam.Server;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool
{
  private final List<ServerConnection> connections = new ArrayList<>();

  public synchronized void add(ServerConnection connection){
    connections.add(connection);
  }
  public synchronized void remove(ServerConnection connection){
    connections.remove(connection);
  }
  public synchronized void broadcast(String broadcastMessage){
    for (ServerConnection connection : connections){
      connection.send(broadcastMessage);
    }
  }
}
