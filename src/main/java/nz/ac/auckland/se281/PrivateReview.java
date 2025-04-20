package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String email;
  private String followUpRequest;

  // activityId,
  // nextReviewNumber,
  // reviewersName,
  // rating,
  // reviewComment,
  // email, followUpRequest
  // thisActivity
  public PrivateReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String email,
      String followUpRequest,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.email = email;
    this.followUpRequest = followUpRequest;
  }

  public String getFollowUpRequest() {
    return followUpRequest;
  }

  public String getEmail() {
    return email;
  }

  @Override
  public void displayReview() {

    for (Review review : thisActivity.getListOfReviews()) {
      // PrivateReview privateReview = (PrivateReview) review;
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          rating, "5", "Private", getReviewId(), reviewersName); //
      System.out.println(reviewComment);
      // if no follow up required, immediate resolved
      if (getFollowUpRequest().equals("n")) {
        MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
        return;
      }

      if (!isItResolved
          && getFollowUpRequest()
              .equals("y")) { // don't get the ""%s\"" double quotes thing in messagecli oesnt look
        // like
        // that
        MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(getEmail());
      }

      if (isItResolved) {
        MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(response);
      }
    }
  }
}
