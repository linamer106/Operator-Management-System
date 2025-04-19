package nz.ac.auckland.se281;

public abstract class Review {

  private String reviewersName;
  private String rating;
  private int reviewNumber;
  private String reviewComment;
  private String reviewId;
  private String activityId;

  public Review(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment) {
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
}
