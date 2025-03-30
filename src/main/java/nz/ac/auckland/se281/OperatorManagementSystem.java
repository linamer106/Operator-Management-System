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

  // OPERATORS_FOUND("There %s %s matching operator%s found%s"),

                   If the keyword specified is *, it should print all the operators in the system. For example, if there are two operators in the system:

                   There are 2 matching operators found:
                     * West Auckland Camel Treks ('WACT-AKL-001' located in 'Auckland | Tāmaki Makaurau')
                     * Parliament Bungee Jump ('PBJ-WLG-001' located in 'Wellington | Te Whanganui-a-Tara')


                   If there is only one operator in the system, then the header should be singular:

                   There is 1 matching operator found:
                     * West Auckland Camel Treks ('WACT-AKL-001' located in 'Auckland | Tāmaki Makaurau')
                     When the quantity is 0, it uses “no” and “operators” (plural), and the sentence ends with a period (“.”).
                     When the quantity is 1, it uses “is” and “operator” (singular), and the sentence ends with a colon (“:”).
                     When the quantity is 2 or more, it uses “are” and “operators” (plural), and the sentence ends with a colon (“:”).
                     This message template has four %s placeholders:


           When a new operator is created, it should be added to the system. The arguments have the following requirements:

       Edit <OPERATOR_NAME>
       Must be at least 3 characters long (surrounding spaces are not counted).
       You will notice the use of single quotes in the test cases. This is because the operator name can be a single word (in which case the single quotes are optional), or multiple words (in which case the single quotes are required). You don’t need to worry about this, as the code provided already handles this and gives you the full name regardless.
       Edit <LOCATION>
       The list of acceptable locations is provided in the Location enum in the Types.java file.
       The user can type in the location in any combination of upper and lower case letters, using either the te reo Māori or English name, or the location’s abbreviation. For example, the user can type in Auckland, auckland, Tāmaki Makaurau, tāmaki makaurau, AKL, or akl for the location Auckland | Tāmaki Makaurau.
       Have a look at the fromString method in the Location enum to see how you can convert a string to a Location enum value. This will be useful. For example, Location.fromString("akl") will return Location.AUCKLAND.
       There are a few other requirements that you need to consider, which are explained below.

       ✭ You do not need to worry about the user typing in too many or too few arguments. You can assume that the user will always type in a command that has the correct number of arguments (this is already handled for you in the code provided).

       ✭ You do not need to worry about test cases where there are multiple errors in the same command. You can assume that the user will always type in a command that has only one error at most.
       // The SEARCH_OPERATORS command searches for operators by keyword in their name or location.

       // if (keyword==*){
       // if (When the quantity is 0, it uses “no” and “operators” (plural), and the sentence ends
       // with a period (“.”).

       // else if (a check to see if there is only one operator in syst.){
       // should print all the operators in the system
       BUT: If there is only one operator in the system, then the header should be singular:

       There is 1 matching operator found:
       * West Auckland Camel Treks ('WACT-AKL-001' located in 'Auckland | Tāmaki Makaurau')
       When the quantity is 1, it uses “is” and “operator” (singular), and the sentence ends with a colon (“:”).
       The first %s is for the verb (i.e., “is” or “are”)
               The second %s is for the number of operators (e.g., “0”, “1”, “2”, etc.)
               The third %s is for the word “operator”, whether you want it to be singular or plural (i.e., “operator” or “operators”)
               The fourth %s is for the colon (“:”) or period (“.”)
               To get the message "There are 2 matching operators found:", you can do one of the following:

               MessageCli.OPERATORS_FOUND.getMessage("are", "2", "s", ":");    // Using the getMessage() method
               MessageCli.OPERATORS_FOUND.printMessage("are", "2", "s", ":");  // Using the printMessage() method




     // else {
     // should print all the operators in the system
    eg: There are 2 matching operators found:
     * West Auckland Camel Treks ('WACT-AKL-001' located in 'Auckland | Tāmaki Makaurau')
     * Parliament Bungee Jump ('PBJ-WLG-001' located in 'Wellington | Te Whanganui-a-Tara')
      }
     When the quantity is 2 or more, it uses “are” and “operators” (plural), and the sentence ends with a colon (“:”).

     // }

      //}
     // still need case where there are operators*/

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
