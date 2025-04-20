package nz.ac.auckland.se281;

public class ExpertReview extends Review {
  String isItRecommended;
  Activity thisActivity;

  public ExpertReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String isItRecommended,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.isItRecommended = isItRecommended;
  }

  @Override
  public void displayReview() {
    super.displayReview();
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        rating, "5", "Expert", getReviewId(), reviewersName); //
  }
}
