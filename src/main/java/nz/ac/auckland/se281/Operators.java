package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.Location;

class Operators {

  private String operatorName;
  private Location locationFound;
  private String locationAbbreviation;
  private int counter;
  private ArrayList<Activity> listOfActivities = new ArrayList<Activity>();

  // public Operators() {
  //   this.operatorName = "";
  //   this.location = ""; //why do this again?
  // }

  public Operators(String operatorName, Location locationFound, int counter) {

    this.operatorName = operatorName;
    this.locationFound = locationFound;
    this.locationAbbreviation = locationFound.getLocationAbbreviation();
    this.counter = counter;
  }

  public String getNextCode(int counter) { // should be private or public?
    return String.format("%03d", counter); // Format as 3-digit with leading zeros
  }

  public String getOperatorCode() {
    String[] operatorNameArrayofSeparateWords = operatorName.split(" ");
    String operatorAbbreviation =
        ""; // did I need to make a new arraylist for this? or is it somehow made?
    for (String word : operatorNameArrayofSeparateWords) {
      operatorAbbreviation = operatorAbbreviation.concat(String.valueOf(word.charAt(0)));
    }
    String operatorNumber = getNextCode(counter);
    String locationCode =
        (operatorAbbreviation + "-" + locationAbbreviation + "-" + operatorNumber);
    return locationCode;
  }

  public void creationMessage() {
    MessageCli.OPERATOR_CREATED.printMessage(
        operatorName,
        getOperatorCode(),
        locationFound.getFullName()); // why does private not make this work?
  }

  public Location getLocationName() {
    return this.locationFound;
  }

  public String getOperatorName() {
    return this.operatorName;
  }

  public boolean isListOfActivitiesEmpty() {
    return this.listOfActivities.isEmpty();
  }

  public void addActivity(Activity activity) {
    this.listOfActivities.add(activity);
  }

  public ArrayList<Activity> getListOfActivities() {
    return this.listOfActivities;
  }
}
