package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private String anonymousOrNot;
  private Activity thisActivity;

  public PublicReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String anonymousOrNot,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    if (anonymousOrNot.equals("y")) { // so this wouldnt work if I used == instead?
      reviewersName = "Anonymous";
    }
  }

  @Override
  public void displayReview() {
    super.displayReview();
    for (Review publicReview : thisActivity.getListOfReviews())
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          publicReview.rating,
          "5",
          "Public",
          publicReview.getReviewId(),
          publicReview.reviewersName); //
  }
}
