package nz.ac.auckland.se281;

public class ExpertReview extends Review {
  private String wouldRecommend = "";
  private Activity thisActivity;

  public ExpertReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String wouldRecommend,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.wouldRecommend = wouldRecommend;
    this.thisActivity = thisActivity;
  }

  public String getWouldRecommend() {
    return wouldRecommend;
  }

  @Override
  public void displayReview() {
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        rating, "5", "Expert", getReviewId(), reviewersName); //
    MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(reviewComment);
    if (getWouldRecommend().equals("y")) {
      MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
    }
    if (isItUploded) {
      MessageCli.REVIEW_ENTRY_IMAGES.printMessage(joinedName);
    }
  }

  public double getRating() {
    return Double.parseDouble(rating);
  }
}
