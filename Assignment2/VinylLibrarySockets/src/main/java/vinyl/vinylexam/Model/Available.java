package vinyl.vinylexam.Model;

public class Available implements LendingState
{
  @Override public void reserve(Vinyl vinyl, int userId)
  {
    vinyl.setReservedBy(userId);
    vinyl.setState(new Reserved());
  }

  @Override public void borrow(Vinyl vinyl, int userId)
  {
    vinyl.setBorrowedBy(userId);
    vinyl.setState(new Borrowed());
  }

  @Override public void returnVinyl(Vinyl vinyl)
  {
      //nothing
  }

  @Override public void removeVinyl(Vinyl vinyl)
  {
    vinyl.setRemoved(true);
  }

  @Override public String getStateName()
  {
    return "Available";
  }


}
