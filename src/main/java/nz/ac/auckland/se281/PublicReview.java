package nz.ac.auckland.se281;

public class PublicReview extends Review {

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
    this.thisActivity = thisActivity;
  }

  @Override
  public void displayReview() {

    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        rating, "5", "Public", getReviewId(), reviewersName); //
    MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(reviewComment);

    if (isItEndorsed) { // implement this
      MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
    }
  }

  public double getRating() {
    return Double.parseDouble(rating);
  }
}
