package vinyl.vinylexam.Model;

public interface LendingState
{
  void reserve(Vinyl vinyl, int userId);
  void borrow(Vinyl vinyl, int userId);
  void returnVinyl(Vinyl vinyl);
  void removeVinyl(Vinyl vinyl);
  String getStateName();
}
