package nz.ac.auckland.se281;

public class PublicReview extends Review {
  String anonymousOrNot;

  public PublicReview(
      String activityId,
      int reviewNumber,
      String reviewersName,
      String rating,
      String reviewComment,
      String anonymousOrNot) {
    super(activityId, reviewNumber, reviewersName, rating, reviewComment);
    this.anonymousOrNot = anonymousOrNot;
  }
}
