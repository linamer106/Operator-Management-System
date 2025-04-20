package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  String email;
  Activity thisActivity;

  public PrivateReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String email,
      Activity thisActivity) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.email = email;
  }
}
