package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  String email;
  Activity thisActivity;
  String followUpRequest;

  // activityId,
  // nextReviewNumber,
  // reviewersName,
  // rating,
  // reviewComment,
  // email, followUpRequest
  // thisActivity
  public PrivateReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String email,
      String followUpRequest,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.email = email;
    this.followUpRequest = followUpRequest;
  }

  @Override
  public void displayReview() {
    super.displayReview();
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        rating, "5", "Private", getReviewId(), reviewersName); //
    System.out.println(reviewComment);
  }
}
