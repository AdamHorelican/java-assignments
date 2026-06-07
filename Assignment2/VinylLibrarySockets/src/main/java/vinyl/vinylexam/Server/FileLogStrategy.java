package vinyl.vinylexam.Server;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileLogStrategy implements LogStrategy
{
  private final String fileName;

  public FileLogStrategy(String fileName){
    this.fileName = fileName;
  }

  @Override public void log(String timestamp, String ipAddress, String message)
  {
    try(PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))){
      writer.println("[" + timestamp + "] [" + ipAddress + "] " + message);
    }
    catch (IOException e){
      System.out.println("Failed to write into file: " + e.getMessage());
    }
  }
}
