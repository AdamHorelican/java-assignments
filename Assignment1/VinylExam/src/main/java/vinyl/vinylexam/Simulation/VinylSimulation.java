package vinyl.vinylexam.Simulation;

import vinyl.vinylexam.Model.Vinyl;
import vinyl.vinylexam.Model.VinylLibrary;

import java.util.List;
import java.util.Random;

public class VinylSimulation implements Runnable
{
  private final VinylLibrary library;
  private final Random random = new Random();

  public VinylSimulation(VinylLibrary library)
  {
    this.library = library;
  }

  @Override
  public void run()
  {
    while (!Thread.currentThread().isInterrupted())
    {
      try
      {
        Thread.sleep(random.nextInt(2000) + 500);

        List<Vinyl> vinyls = library.getVinyls();
        if (vinyls.isEmpty()) continue;

        Vinyl vinyl = vinyls.get(random.nextInt(vinyls.size()));
        int userId = random.nextInt(9) + 2; // between 2-10
        int action = random.nextInt(4);

        switch (action)
        {
          case 0 -> library.borrowVinyl(vinyl, userId);
          case 1 -> library.reserveVinyl(vinyl, userId);
          case 2 -> library.returnVinyl(vinyl);
          case 3 -> library.removeVinyl(vinyl);
        }
      }
      catch (InterruptedException e)
      {
        Thread.currentThread().interrupt();
      }
    }
  }
}