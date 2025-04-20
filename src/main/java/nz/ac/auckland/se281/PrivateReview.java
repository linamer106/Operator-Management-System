package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  String email;
  Activity thisActivity;

  public PrivateReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String email,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.email = email;
  }

  @Override
  public void displayReview() {
    super.displayReview();
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        rating, "5", "Private", getReviewId(), reviewersName); //
  }
}
