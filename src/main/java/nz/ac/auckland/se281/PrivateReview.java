package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String email;
  private Activity thisActivity;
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

  // @Override
  // public void displayReview() {
  //   super.displayReview();
  //   MessageCli.REVIEW_ENTRY_HEADER.printMessage(
  //       rating, "5", "Private", getReviewId(), reviewersName); //
  //   System.out.println(reviewComment);
  //   // if no follow up required, immediate resolved
  //   if (followUpRequest.equals("n")) {
  //     MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
  //     return;
  //   }

  //   if (!isItResolved
  //       && followUpRequest.equals(
  //           "y")) { // don't get the ""%s\"" double quotes thing in messagecli oesnt look like
  // that
  //     MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(email);
  //   }

  //   if (isItResolved) {
  //     MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(response);
  //   }
  // }
}
