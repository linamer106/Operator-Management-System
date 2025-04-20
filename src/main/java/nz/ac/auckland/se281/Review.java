package nz.ac.auckland.se281;

public abstract class Review {

  protected String reviewersName;
  protected String rating;
  protected int reviewNumber;
  protected String reviewComment;
  protected String reviewId;
  protected String activityId;
  protected Activity thisActivity;
  protected boolean isItEndorsed = false; // would it change based on operarormanagement code?
  protected boolean isItResolved = false;
  protected boolean isItUploded = false;
  protected String response;
  protected String imageName;
  protected String joinedName;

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
    return "R" + reviewNumber;
  }

  public abstract void displayReview();
}
