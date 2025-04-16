package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

class Activity {

  String activityName;
  String operatorCode;
  int operatorId;
  String activityType;
  int counterTwo;

  public Activity(
      String activityName, String activityType, String operatorCode, int operatorId) { // continue
    this.activityName = activityName;
    this.activityType = ActivityType.fromString(activityType).toString();
    this.operatorCode = operatorCode;
    this.operatorId = operatorId;
  }

  public String getActivityCode(Operators matchingOperator) {
    return matchingOperator.getOperatorCode() + "-" + getOperatorId();
  }

  public String getActivityType() {
    return this.activityType;
  }

  public String getOperatorId() {
    counterTwo++;
    return String.format("%03d", operatorId); // complete
  }

  public String getActivityName() {
    return this.activityName;
  }
}
