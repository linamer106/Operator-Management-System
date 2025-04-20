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
      this.reviewersName = "Anonymous";
    }
  }

  // @Override
  // public void displayReview() {
  //   super.displayReview();
  //   MessageCli.REVIEW_ENTRY_HEADER.printMessage(
  //       rating, "5", "Public", getReviewId(), reviewersName); //
  //   System.out.println(reviewComment);

  //   if (isItEndorsed) { // implement this
  //     MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
  //   }
  // }
}
