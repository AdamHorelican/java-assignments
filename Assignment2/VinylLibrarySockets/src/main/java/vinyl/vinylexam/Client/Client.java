package vinyl.vinylexam.Client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vinyl.vinylexam.View.VinylController;
import vinyl.vinylexam.ViewModel.VinylViewModel;

public class Client extends Application
{
  @Override public void start(Stage stage) throws Exception
  {
    ClientConnection clientConnection = new ClientConnection("localhost", 2910);

    VinylViewModel viewModel = new VinylViewModel(clientConnection);

    Thread listenerThread = new Thread(clientConnection);
    listenerThread.setDaemon(true);
    listenerThread.start();

    FXMLLoader loader = new FXMLLoader(
        Client.class.getResource("/vinyl/vinylexam/vinylsView.fxml"));
    Scene scene = new Scene(loader.load(), 700, 500);

    VinylController controller = loader.getController();
    controller.init(viewModel);

    stage.setTitle("Vinyl Library - Client");
    stage.setScene(scene);
    stage.show();
  }

  public static void main(String[] args)
  {
    launch();
  }
}
