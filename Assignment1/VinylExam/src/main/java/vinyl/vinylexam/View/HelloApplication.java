package vinyl.vinylexam.View;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.Model.VinylLibrary;
import vinyl.vinylexam.Simulation.VinylSimulation;
import vinyl.vinylexam.ViewModel.VinylViewModel;

import java.io.IOException;

public class HelloApplication extends Application
{
  @Override
  public void start(Stage stage) throws IOException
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

    VinylViewModel viewModel = new VinylViewModel(library, 1);

    Thread simulator = new Thread(new VinylSimulation(library));
    simulator.setDaemon(true);
    simulator.start();

    FXMLLoader loader = new FXMLLoader(
        HelloApplication.class.getResource("/vinyl/vinylexam/vinylsView.fxml"));
    Scene scene = new Scene(loader.load(), 700, 500);

    VinylController controller = loader.getController();
    controller.init(viewModel);

    stage.setTitle("Vinyl Library");
    stage.setScene(scene);
    stage.show();
  }
}
