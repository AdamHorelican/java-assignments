package vinyl.vinylexam.ViewModel;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import vinyl.vinylexam.Client.ClientConnection;
import vinyl.vinylexam.Model.Vinyl;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class VinylViewModel implements PropertyChangeListener
{
  private final ClientConnection clientConnection;
  private final ObservableList<Vinyl> vinylList = FXCollections.observableArrayList();
  private int currentUserId;
  private final PropertyChangeSupport support = new PropertyChangeSupport(this);


  public VinylViewModel(ClientConnection clientConnection)
  {
    this.clientConnection = clientConnection;
    this.currentUserId = 1;
    clientConnection.addPropertyChangeListener(this);
  }

  @Override
  public void propertyChange(PropertyChangeEvent evt)
  {
    Platform.runLater(() ->
    {
      switch (evt.getPropertyName())
      {
        case "allVinyls" ->
        {
          Vinyl[] vinyls = (Vinyl[]) evt.getNewValue();
          vinylList.setAll(vinyls);
        }
        case "vinylUpdate" -> {
          Vinyl updated = (Vinyl) evt.getNewValue();
          boolean found = false;
          for (int i = 0; i < vinylList.size(); i++) {
            if (vinylList.get(i).getTitle().equals(updated.getTitle())) {
              vinylList.set(i, updated);
              found = true;
              break;
            }
          }
          if (!found) {
            vinylList.add(updated);
          }
        }
        case "vinylRemoved" ->
        {
          String title = (String) evt.getNewValue();
          vinylList.removeIf(v -> v.getTitle().equals(title));
        }
        case "error" ->
        {
          String errorMessage = (String) evt.getNewValue();
          support.firePropertyChange("error", null, errorMessage);
        }
      }
    });
  }

  public void addPropertyChangeListener(PropertyChangeListener listener)
  {
    support.addPropertyChangeListener(listener);
  }

  public void borrow(Vinyl vinyl)
  {
    clientConnection.sendBorrow(vinyl.getTitle(), currentUserId);
  }

  public void reserve(Vinyl vinyl)
  {
    clientConnection.sendReserve(vinyl.getTitle(), currentUserId);
  }

  public void returnVinyl(Vinyl vinyl)
  {
    clientConnection.sendReturn(vinyl.getTitle());
  }

  public void remove(Vinyl vinyl)
  {
    clientConnection.sendRemove(vinyl.getTitle());
  }

  public void addVinyl(Vinyl vinyl)
  {
    clientConnection.sendAdd(vinyl.getTitle(), vinyl.getArtist(), vinyl.getReleaseYear());
  }

  public ObservableList<Vinyl> getVinylList()
  {
    return vinylList;
  }

  public int getCurrentUserId()
  {
    return currentUserId;
  }

  public void setCurrentUserId(int id)
  {
    this.currentUserId = id;
  }
}
