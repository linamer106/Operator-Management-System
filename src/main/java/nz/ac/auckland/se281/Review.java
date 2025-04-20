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
    return "R" + reviewNumber;
  }

  public void displayReview() {

    // get message for each review in activity specific review array
    // "  * [%s/%s] %s review (%s) by '%s'"

    if (thisActivity.getListOfReviews().isEmpty()) {
      // REVIEWS_FOUND("There %s %s review%s for activity '%s'."),
      // There are no reviews for activity 'River Rush'.
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", thisActivity.getActivityName());
    } else if (thisActivity.getListOfReviews().size() == 1) {
      // There is 1 review for activity 'Close Encounters of the Lake'.
      MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", thisActivity.getActivityName());
    } else {
      MessageCli.REVIEWS_FOUND.printMessage(
          // There are 2 reviews for activity 'Close Encounters of the Lake'.
          "are",
          String.valueOf(thisActivity.getListOfReviews().size()),
          "s",
          thisActivity.getActivityName());
    }

    for (Review review : thisActivity.getListOfReviews()) {

      if (review instanceof PrivateReview) {
        PrivateReview privateReview = (PrivateReview) review;
        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
            rating, "5", "Private", getReviewId(), reviewersName); //
        System.out.println(reviewComment);
        // if no follow up required, immediate resolved
        if (privateReview.getFollowUpRequest().equals("n")) {
          MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
          return;
        }

        if (!isItResolved
            && privateReview
                .getFollowUpRequest()
                .equals(
                    "y")) { // don't get the ""%s\"" double quotes thing in messagecli oesnt look
          // like
          // that
          MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(privateReview.getEmail());
        }

        if (isItResolved) {
          MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(response);
        }
      }

      if (review instanceof PublicReview) {
        PublicReview publicReview = (PublicReview) review;
        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
            rating, "5", "Public", getReviewId(), reviewersName); //
        System.out.println(reviewComment);

        if (isItEndorsed) { // implement this
          MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
        }
      }

      if (review instanceof ExpertReview) {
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
}
