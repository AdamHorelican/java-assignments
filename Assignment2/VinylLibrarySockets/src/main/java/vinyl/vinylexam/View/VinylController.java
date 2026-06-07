package vinyl.vinylexam.View;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.ViewModel.VinylViewModel;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;

public class VinylController implements PropertyChangeListener
{
  @FXML private TableView<Vinyl> vinylTableView;
  @FXML private TableColumn<Vinyl, String> titleColumn;
  @FXML private TableColumn<Vinyl, String> artistColumn;
  @FXML private TableColumn<Vinyl, String> releaseYearColumn;
  @FXML private TableColumn<Vinyl, String> statusColumn;
  @FXML private TextField userIdField;

  private VinylViewModel viewModel;

  public void init(VinylViewModel viewModel)
  {
    this.viewModel = viewModel;
    viewModel.addPropertyChangeListener(this);

    vinylTableView.setItems(viewModel.getVinylList());

    titleColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getTitle()));

    artistColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(cellData.getValue().getArtist()));

    releaseYearColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(String.valueOf(cellData.getValue().getReleaseYear())));

    statusColumn.setCellValueFactory(cellData -> {
      Vinyl vinyl = cellData.getValue();
      String status = vinyl.getStateName();
      if (vinyl.getFlagForRemoval()) status += " ⚑";
      return new SimpleStringProperty(status);
    });

    userIdField.setText(String.valueOf(viewModel.getCurrentUserId()));
  }

  private void readUserId()
  {
    try {
      int id = Integer.parseInt(userIdField.getText().trim());
      viewModel.setCurrentUserId(id);
    }
    catch (NumberFormatException e) {
      // keep existing userId
    }
  }

  @FXML private void onBorrow()
  {
    Vinyl selected = vinylTableView.getSelectionModel().getSelectedItem();
    if (selected == null) return;
    readUserId();
    viewModel.borrow(selected);
  }

  @FXML private void onReserve()
  {
    Vinyl selected = vinylTableView.getSelectionModel().getSelectedItem();
    if (selected == null) return;
    readUserId();
    viewModel.reserve(selected);
  }

  @FXML private void onReturn()
  {
    Vinyl selected = vinylTableView.getSelectionModel().getSelectedItem();
    if (selected == null) return;
    viewModel.returnVinyl(selected);
  }

  @FXML private void onRemove()
  {
    Vinyl selected = vinylTableView.getSelectionModel().getSelectedItem();
    if (selected == null) return;
    viewModel.remove(selected);
  }

  @FXML private void onAddVinyl()
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/vinyl/vinylexam/addVinylView.fxml"));
      Stage modal = new Stage();
      modal.initModality(Modality.APPLICATION_MODAL);
      modal.setTitle("Add Vinyl");
      modal.setScene(new Scene(loader.load()));

      AddVinylController controller = loader.getController();
      controller.init(viewModel, modal);

      modal.showAndWait();
    }
    catch (IOException e)
    {
      e.printStackTrace();
    }
  }

  @Override public void propertyChange(PropertyChangeEvent evt)
  {
    if (evt.getPropertyName().equals("error"))
    {
      Platform.runLater(() ->
      {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText((String) evt.getNewValue());
        alert.show();
      });
    }
  }
}
