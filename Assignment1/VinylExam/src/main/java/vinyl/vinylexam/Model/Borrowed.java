package vinyl.vinylexam.Model;

public class Borrowed implements LendingState
{
  @Override public void reserve(Vinyl vinyl, int userId)
  {
    if (vinyl.getFlagForRemoval()){
      System.out.println("Cant be reserved, it is marked for removal!");
      return;
    }
    vinyl.setReservedBy(userId);
    vinyl.setState(new BorrowedAndReserved());
  }

  @Override public void borrow(Vinyl vinyl, int userId)
  {
    System.out.println("Already Borrowed!");
  }

  @Override public void returnVinyl(Vinyl vinyl)
  {
    if (vinyl.getFlagForRemoval()){
     vinyl.setRemoved(true);
     return;
    }
    vinyl.setState(new Available());
  }

  @Override public void removeVinyl(Vinyl vinyl)
  {
    vinyl.setFlagForRemoval(true);
  }

  @Override public String getStateName()
  {
    return "Borrowed";
  }
}
