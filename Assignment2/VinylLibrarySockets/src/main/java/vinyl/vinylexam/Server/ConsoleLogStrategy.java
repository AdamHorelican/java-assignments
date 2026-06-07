package vinyl.vinylexam.Server;

public class ConsoleLogStrategy implements LogStrategy
{

  @Override public void log(String timestamp, String ipAddress, String message)
  {
    System.out.println("[" + timestamp + "] [" + ipAddress + "] " + message);
  }
}
