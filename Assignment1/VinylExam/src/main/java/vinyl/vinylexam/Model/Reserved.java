package vinyl.vinylexam.Model;

public class Reserved implements LendingState
{
  @Override public void reserve(Vinyl vinyl, int userId)
  {
    System.out.println("Cant reserve, already done");
  }

  @Override public void borrow(Vinyl vinyl, int userId)
  {
    if (userId == vinyl.getReservedBy()){
      vinyl.setBorrowedBy(userId);
      vinyl.setState(new Borrowed());
    }
  }

  @Override public void returnVinyl(Vinyl vinyl)
  {
    System.out.println("Cant return vinyl.");
  }

  @Override public void removeVinyl(Vinyl vinyl)
  {
    vinyl.setFlagForRemoval(true);
  }

  @Override public String getStateName()
  {
    return "Reserved";
  }
}
