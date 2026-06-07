package vinyl.vinylexam.ViewModel;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.Model.VinylLibrary;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class VinylViewModel implements PropertyChangeListener
{
  private final VinylLibrary library;
  private ObservableList<Vinyl> vinylList = FXCollections.observableArrayList();
  private int currentUserId;

  public VinylViewModel(VinylLibrary library, int currentUserId)
  {
    this.library = library;
    this.currentUserId = currentUserId;
    library.addPropertyChangeListener(this);
    vinylList.setAll(library.getVinyls());
  }

  @Override
  public void propertyChange(PropertyChangeEvent evt)
  {
    Platform.runLater(() -> vinylList.setAll(library.getVinyls()));
  }

  public void borrow(Vinyl vinyl) { library.borrowVinyl(vinyl, currentUserId); }
  public void reserve(Vinyl vinyl) { library.reserveVinyl(vinyl, currentUserId); }
  public void returnVinyl(Vinyl vinyl) { library.returnVinyl(vinyl); }
  public void remove(Vinyl vinyl) { library.removeVinyl(vinyl); }
  public void addVinyl(Vinyl vinyl) { library.addVinyl(vinyl); }

  public ObservableList<Vinyl> getVinylList() { return vinylList; }
  public int getCurrentUserId() { return currentUserId; }
  public void setCurrentUserId(int id) { this.currentUserId = id; }
}
