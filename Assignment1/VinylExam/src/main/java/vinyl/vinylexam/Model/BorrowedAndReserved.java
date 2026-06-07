package vinyl.vinylexam.Model;

public class BorrowedAndReserved implements LendingState
{
  @Override public void reserve(Vinyl vinyl, int userId)
  {
    System.out.println("Cant be reserved!");
  }

  @Override public void borrow(Vinyl vinyl, int userId)
  {
    System.out.println("Already borrowed");
  }

  @Override public void returnVinyl(Vinyl vinyl)
  {
    vinyl.setState(new Reserved());
  }

  @Override public void removeVinyl(Vinyl vinyl)
  {
    vinyl.setFlagForRemoval(true);
  }

  @Override public String getStateName()
  {
    return "BorrowedAndReserved";
  }
}
