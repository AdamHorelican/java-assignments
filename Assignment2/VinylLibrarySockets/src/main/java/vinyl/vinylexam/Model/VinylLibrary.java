package vinyl.vinylexam.Model;

import java.util.ArrayList;
import java.util.List;

public class VinylLibrary
{
  private final List<Vinyl> vinyls = new ArrayList<>();

  public synchronized void addVinyl(Vinyl vinyl)
  {
    vinyls.add(vinyl);
  }

  public synchronized List<Vinyl> getVinyls()
  {
    return new ArrayList<>(vinyls);
  }

  public synchronized void borrowVinyl(Vinyl vinyl, int userId)
  {
    vinyl.getState().borrow(vinyl, userId);
  }

  public synchronized void reserveVinyl(Vinyl vinyl, int userId)
  {
    vinyl.getState().reserve(vinyl, userId);
  }

  public synchronized void returnVinyl(Vinyl vinyl)
  {
    vinyl.getState().returnVinyl(vinyl);
    if (vinyl.getRemoved())
    {
      vinyls.remove(vinyl);
    }
  }

  public synchronized void removeVinyl(Vinyl vinyl)
  {
    vinyl.getState().removeVinyl(vinyl);
    if (vinyl.getRemoved())
    {
      vinyls.remove(vinyl);
    }
  }
}