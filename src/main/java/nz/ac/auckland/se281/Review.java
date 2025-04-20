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
  protected String response;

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

  public void displayReview() {

    // get message for each review in activity specific review array
    // "  * [%s/%s] %s review (%s) by '%s'"

    if (thisActivity.getListOfReviews().isEmpty()) {
      // REVIEWS_FOUND("There %s %s review%s for activity '%s'."),
      // There are no reviews for activity 'River Rush'.
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", thisActivity.getActivityName());
    } else {
      if (thisActivity.getListOfReviews().size() == 1) {
        // There is 1 review for activity 'Close Encounters of the Lake'.
        MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", thisActivity.getActivityName());
        MessageCli.REVIEWS_FOUND.printMessage(
            // There are 2 reviews for activity 'Close Encounters of the Lake'.
            "are",
            String.valueOf(thisActivity.getListOfReviews().size()),
            "s",
            thisActivity.getActivityName());
      }
    }
  }
}
