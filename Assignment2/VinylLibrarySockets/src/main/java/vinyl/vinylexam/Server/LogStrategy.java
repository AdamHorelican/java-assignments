package vinyl.vinylexam.Server;

public interface LogStrategy
{
  void log(String timestamp, String ipAddress, String message);
}
