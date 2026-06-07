package vinyl.vinylexam.Server;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Log
{
  private static Log instance;
  private static String currentDate;
  private static DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  private List<LogStrategy> strategies = new ArrayList<>();

  private Log(String date){
    strategies.add(new ConsoleLogStrategy());
    strategies.add(new FileLogStrategy(date + ".log"));
  }

  public static synchronized Log getInstance(){
    String today = LocalDate.now().toString();
    if (instance == null || !today.equals(currentDate)){
      currentDate = today;
      instance = new Log(today);
    }
    return instance;
  }

  public void log(String ipAddress, String message){
    String timestamp = LocalDateTime.now().format(timeFormatter);
    for (LogStrategy strategy : strategies){
      strategy.log(timestamp, ipAddress , message);
    }
  }
}