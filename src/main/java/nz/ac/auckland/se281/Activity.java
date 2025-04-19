package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.ActivityType;

class Activity {

  private String activityName;
  private int operatorId = 0;
  private String activityType;
  private ArrayList<Review> listOfReviews = new ArrayList<Review>();

  public Activity(
      String activityName, String activityType, String operatorCode, int operatorId) { // continue
    this.activityName = activityName;
    this.activityType = ActivityType.fromString(activityType).toString();
    this.operatorId = operatorId;
  }

  public String getActivityCode(Operators matchingOperator) {
    return matchingOperator.getOperatorCode() + "-" + getOperatorId();
  }

  public String getActivityType() {
    return this.activityType;
  }

  public String getOperatorId() {
    return String.format("%03d", operatorId); // complete
  }

  public String getActivityName() {
    return this.activityName;
  }

  public boolean isListOfReviewsEmpty() {
    return this.listOfReviews.isEmpty();
  }

  public void addReview(Review review) {
    this.listOfReviews.add(review);
  }

  public ArrayList<Review> getListOfReviews() {
    return this.listOfReviews;
  }

  public int getNextReviewNumber() {
    return getListOfReviews().size() + 1; // Format as 3-digit with leading zeros
  }
}
