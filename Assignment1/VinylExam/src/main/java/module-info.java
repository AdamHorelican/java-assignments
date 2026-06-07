module vinyl.vinylexam {
  requires javafx.controls;
  requires javafx.fxml;
  requires java.desktop;

  opens vinyl.vinylexam.Model to javafx.fxml, javafx.base;
  opens vinyl.vinylexam.View to javafx.fxml, javafx.graphics;
  opens vinyl.vinylexam.ViewModel to javafx.fxml;
  opens vinyl.vinylexam.Simulation to javafx.fxml;
}
