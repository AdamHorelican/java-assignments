package vinyl.vinylexam.View;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.ViewModel.VinylViewModel;

import java.time.Year;

public class AddVinylController
{
  @FXML private TextField titleField;
  @FXML private TextField artistField;
  @FXML private TextField yearField;
  @FXML private Label errorLabel;

  private VinylViewModel viewModel;
  private Stage stage;

  public void init(VinylViewModel viewModel, Stage modal)
  {
    this.viewModel = viewModel;
    this.stage = modal;
  }

  @FXML private void onConfirm()
  {
    String title = titleField.getText().trim();
    String artist = artistField.getText().trim();
    String yearText = yearField.getText().trim();

    if (title.isEmpty() || artist.isEmpty() || yearText.isEmpty())
    {
      errorLabel.setText("All fields are required.");
      return;
    }

    try
    {
      int year = Integer.parseInt(yearText);
      if (year < 1700 || year > Year.now().getValue())
      {
        errorLabel.setText("Release year must be between 1700 and 2025.");
        return;
      }
      viewModel.addVinyl(new Vinyl(title, artist, year));
      stage.close();
    }
    catch (NumberFormatException e)
    {
      errorLabel.setText("Release year must be a number.");
    }
  }

  @FXML private void onCancel()
  {
    stage.close();
  }
}
