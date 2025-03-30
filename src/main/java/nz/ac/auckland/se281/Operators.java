package nz.ac.auckland.se281;

class Operators {

  private String operatorName;
  private String locationFound;
  private String locationAbbreviation;
  private int counter = 1;

  // public Operators() {
  //   this.operatorName = "";
  //   this.location = ""; //why do this again?
  // }

  public Operators(String operatorName, String locationFound, String locationAbbreviation) {
    this.operatorName = operatorName;
    this.locationFound = locationFound;
    this.locationAbbreviation = locationAbbreviation;
  }

  private String getNextCode() { // should be private or public?
    return String.format("%03d", counter++); // Format as 3-digit with leading zeros
  }

  private String getOperatorCode() {
    String[] operatorNameArrayofSeparateWords = operatorName.split(" ");
    String operatorAbbreviation =
        ""; // did I need to make a new arraylist for this? or is it somehow made?
    for (String word : operatorNameArrayofSeparateWords) {
      locationAbbreviation = locationAbbreviation.concat(String.valueOf(word.charAt(0)));
    }
    String operatorNumber = getNextCode();
    String locationCode =
        (locationAbbreviation + "-" + locationAbbreviation + "-" + operatorNumber);
    return locationCode;
  }

  public void creationMessage() {
    MessageCli.OPERATOR_CREATED.printMessage(
        operatorName, getOperatorCode(), locationFound); // why does private not make this work?
  }
}
