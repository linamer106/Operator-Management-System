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

    for (Review review : thisActivity.getListOfReviews()) {

      ExpertReview expertReview = (ExpertReview) review;
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          rating, "5", "Expert", getReviewId(), reviewersName); //
      System.out.println(reviewComment);

      if (expertReview.getWouldRecommend().equals("y")) {
        MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
      }
    }
  }
}
