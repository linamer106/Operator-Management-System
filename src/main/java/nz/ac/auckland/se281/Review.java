package nz.ac.auckland.se281;

public abstract class Review {

  private String reviewersName;
  private int rating;
  private int reviewNumber;
  private String reviewComment;
  private String reviewId;
  private String activityId;
  private static int reviewNumberR = 0;

  public Review(
      String activityId, int reviewNumber, String reviewersName, int rating, String reviewComment) {
    this.activityId = activityId;
    this.reviewersName = reviewersName;
    this.rating = rating;
    this.reviewComment = reviewComment;
    this.reviewNumber = reviewNumber;
  }

  public String getReviewId() {
    return activityId + "-" + getReviewNumber();
  }

  private String getReviewNumber() {
    return String.format("%03d", reviewNumber); // complete
  }

  public String getReviewIdwithReviewCode() {
    return getReviewId() + "-" + getReviewCode();
  }

  private String getReviewCode() {
    return "R" + getReviewNumberR();
  }

  public int getReviewNumberR() {
    reviewNumberR++;
    return reviewNumberR;
  }
}
