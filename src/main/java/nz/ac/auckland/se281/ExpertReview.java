package nz.ac.auckland.se281;

public class ExpertReview extends Review {
  private String wouldRecommend;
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
  }

  public String getWouldRecommend() {
    return wouldRecommend;
  }

  // @Override
  // public void displayReview() {
  //   super.displayReview();
  //   MessageCli.REVIEW_ENTRY_HEADER.printMessage(
  //       rating, "5", "Expert", getReviewId(), reviewersName); //
  //   System.out.println(reviewComment);

  //   if (wouldRecommend.equals("y")) {
  //     MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
  //   }
  // }
}
