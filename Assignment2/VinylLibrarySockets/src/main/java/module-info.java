module vinyl.vinylexam {
  requires javafx.controls;
  requires javafx.fxml;
  requires java.desktop;
  requires com.google.gson;

  opens vinyl.vinylexam.Model to javafx.fxml, javafx.base, com.google.gson;
  opens vinyl.vinylexam.View to javafx.fxml, javafx.graphics;
  opens vinyl.vinylexam.ViewModel to javafx.fxml;
  opens vinyl.vinylexam.Client to javafx.graphics, com.google.gson;
  opens vinyl.vinylexam.Server to javafx.graphics, com.google.gson;
}