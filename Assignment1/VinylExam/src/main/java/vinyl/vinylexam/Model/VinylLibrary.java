package vinyl.vinylexam.Model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VinylLibrary
{
  private ArrayList<Vinyl> vinyls;
  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  public VinylLibrary()
  {
    this.vinyls = new ArrayList<>();
  }

  public void addPropertyChangeListener(PropertyChangeListener listener)
  {
    support.addPropertyChangeListener(listener);
  }

  public synchronized void addVinyl(Vinyl vinyl)
  {
    vinyls.add(vinyl);
    support.firePropertyChange("vinyls", null, vinyls);
  }

  public synchronized List<Vinyl> getVinyls()
  {
    return Collections.unmodifiableList(vinyls);
  }

  public synchronized void borrowVinyl(Vinyl vinyl, int userId)
  {
    vinyl.getState().borrow(vinyl, userId);
    support.firePropertyChange("vinyls", null, vinyls);
  }

  public synchronized void reserveVinyl(Vinyl vinyl, int userId)
  {
    vinyl.getState().reserve(vinyl, userId);
    support.firePropertyChange("vinyls", null, vinyls);
  }

  public synchronized void returnVinyl(Vinyl vinyl)
  {
    vinyl.getState().returnVinyl(vinyl);
    if (vinyl.getRemoved())
    {
      vinyls.remove(vinyl);
    }
    support.firePropertyChange("vinyls", null, vinyls);
  }

  public synchronized void removeVinyl(Vinyl vinyl)
  {
    vinyl.getState().removeVinyl(vinyl);
    if (vinyl.getRemoved())
    {
      vinyls.remove(vinyl);
    }
    support.firePropertyChange("vinyls", null, vinyls);
  }
}
