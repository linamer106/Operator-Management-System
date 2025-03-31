package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  ArrayList<Operators> listOfOperators = new ArrayList<Operators>();
  Map<Location, Integer> counter = new HashMap<>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    if (listOfOperators.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    }

    if ("*".equals(keyword)) { // what about null?
      ArrayList<String> operatorInListList = new ArrayList<>();

      for (Operators operatorInList : listOfOperators) {
        operatorInListList.add(
            MessageCli.OPERATOR_ENTRY.getMessage(
                operatorInList.getOperatorName(),
                operatorInList.getOperatorCode(),
                operatorInList.getLocationName().getFullName()));

        if (operatorInListList.size() == 1) {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
          for (String itemsInOperatorList : operatorInListList) {
            System.out.println(itemsInOperatorList);
          }
        } else {
          MessageCli.OPERATORS_FOUND.printMessage(
              "are", String.valueOf(operatorInListList.size()), "s", ":");
          for (String itemsInOperatorList : operatorInListList) {
            System.out.println(itemsInOperatorList);
          }
        }
      }
    } else if (listOfOperators.contains(keyword)) {
      ArrayList<String> matchingItemsList = new ArrayList<>();
      for (Operators matchingOperator : listOfOperators) {
        if (matchingOperator.getLocationName().getFullName().contains(keyword)
            || matchingOperator.getOperatorName().contains(keyword)) {
          matchingItemsList.add(
              MessageCli.OPERATOR_ENTRY.getMessage(
                  matchingOperator.getOperatorName(),
                  matchingOperator.getOperatorCode(),
                  matchingOperator.getLocationName().getFullName()));

          if (matchingItemsList.size() == 1) {
            MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
            for (String itemInMatchList : matchingItemsList) {
              System.out.println(itemInMatchList);
            }
          } else {
            MessageCli.OPERATORS_FOUND.printMessage(
                "are", String.valueOf(matchingItemsList.size()), "s", ":");
            for (String itemInMatchList : matchingItemsList) {
              System.out.println(itemInMatchList);
            }
          }
        }
      }
    }
  }

  /*Code requirements:

           When a new operator is created, it should be added to the system. The arguments have the following requirements:
       Edit <OPERATOR_NAME>
       Must be at least 3 characters long (surrounding spaces are not counted).
       You will notice the use of single quotes in the test cases. This is because the operator name can be a single word (in which case the single quotes are optional), or multiple words (in which case the single quotes are required). You don’t need to worry about this, as the code provided already handles this and gives you the full name regardless.
       Edit <LOCATION>
       The list of acceptable locations is provided in the Location enum in the Types.java file.
       The user can type in the location in any combination of upper and lower case letters, using either the te reo Māori or English name, or the location’s abbreviation. For example, the user can type in Auckland, auckland, Tāmaki Makaurau, tāmaki makaurau, AKL, or akl for the location Auckland | Tāmaki Makaurau.
       Have a look at the fromString method in the Location enum to see how you can convert a string to a Location enum value. This will be useful. For example, Location.fromString("akl") will return Location.AUCKLAND.
       There are a few other requirements that you need to consider, which are explained below.
  */

  public void createOperator(String operatorName, String location) {
    Location locationFound = Location.fromString(location);
    // creating a new operator:
    int locationCounter = 1;
    if (counter.containsKey(locationFound)) {
      locationCounter = counter.get(locationFound) + 1;
      counter.put(locationFound, locationCounter);
    } else {
      counter.put(locationFound, locationCounter); // still need this if initial is 1?
    }

    for (Operators recurringOperator : listOfOperators) {
      if (recurringOperator.getLocationName().getFullName().equals(locationFound.getFullName())
          && recurringOperator.getOperatorName().equals(operatorName)) { // Exact match check
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            operatorName, locationFound.getFullName());
        return;
      }
    }

    Operators newOperator = new Operators(operatorName, locationFound, locationCounter);
    listOfOperators.add(newOperator);
    newOperator.creationMessage();
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  // .split() thn access char1 of each
  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
