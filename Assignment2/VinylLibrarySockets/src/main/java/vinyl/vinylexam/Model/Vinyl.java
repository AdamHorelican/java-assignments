package vinyl.vinylexam.Model;

public class Vinyl
{
  private String title;
  private String artist;
  private int releaseYear;
  private transient LendingState state;
  private String stateName = "Available";
  private int reservedBy;
  private int borrowedBy;
  private boolean flagForRemoval;
  private boolean removed;

  public Vinyl(String title, String artist, int releaseYear){
    this.title = title;
    this.artist = artist;
    this.releaseYear = releaseYear;
    this.state = new Available();
  }
  public String getTitle()
  {
    return title;
  }

  public String getArtist()
  {
    return artist;
  }

  public int getReleaseYear()
  {
    return releaseYear;
  }

  public void setState(LendingState state)
  {
    this.state = state;
    this.stateName = state.getStateName();
  }

  public String getStateName()
  {
    return stateName;
  }

  public int getReservedBy()
  {
    return reservedBy;
  }

  public void setReservedBy(int userId){
    this.reservedBy = userId;
  }
  public void setBorrowedBy(int userId){
    this.borrowedBy = userId;
  }

  public void setFlagForRemoval(boolean removal){
    this.flagForRemoval = removal;
  }

  public int getBorrowedBy()
  {
    return borrowedBy;
  }

  public LendingState getState()
  {
    return state;
  }

  public boolean getFlagForRemoval(){
    return flagForRemoval;
  }

  public void setRemoved(boolean removed){
    this.removed = removed;
  }
  public boolean getRemoved(){
    return removed;
  }

  @Override public String toString()
  {
    return "Vinyl{" + "title='" + title + '\'' + ", artist='" + artist + '\''
        + ", releaseYear=" + releaseYear + '}';
  }
}
