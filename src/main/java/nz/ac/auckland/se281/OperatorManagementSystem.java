package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private ArrayList<Operators> listOfOperators =
      new ArrayList<Operators>(); // now style fixed or different issue?
  private Map<Location, Integer> counter = new HashMap<>();
  private ArrayList<String> listOfImages =
      new ArrayList<String>(); // would this work if ket in expert review class?

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public ArrayList<Operators> getListOfOperators() {
    return listOfOperators;
  }

  public void searchOperators(String keyword) {
    if (listOfOperators.isEmpty()) { // test this!!!
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      return;
    }

    // if insert * you display all Operators:
    if ("*".equals(keyword)) { // what about null?
      ArrayList<String> operatorInListList = new ArrayList<>();
      // creating a list of all operators in list
      for (Operators operatorInList : listOfOperators) {
        operatorInListList.add(
            MessageCli.OPERATOR_ENTRY.getMessage(
                operatorInList.getOperatorName(),
                operatorInList.getOperatorCode(),
                operatorInList.getLocationName().getFullName()));
      }

      if (operatorInListList.isEmpty()) { // test this!!!
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
        return;
      } else {
        // the OPERATORS_FOUND message changes depending on the number of items in list:
        if (operatorInListList.size() == 1) {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        } else {
          MessageCli.OPERATORS_FOUND.printMessage(
              "are", String.valueOf(operatorInListList.size()), "s", ":");
        }
        // printing out all the operators in list:
        for (String itemsInOperatorList : operatorInListList) {
          System.out.println(itemsInOperatorList);
        }
      }
    }
    // creating a list of operators that have the 'keyword' in them:
    else {
      ArrayList<String> matchingItemsList = new ArrayList<>();
      for (Operators matchingOperator : listOfOperators) {
        if (matchingOperator
                .getLocationName()
                .getFullName()
                .toLowerCase()
                .contains(keyword.trim().toLowerCase())
            || matchingOperator
                .getLocationName()
                .getLocationAbbreviation()
                .toLowerCase()
                .contains(keyword.trim().toLowerCase())
            || matchingOperator.getOperatorName().toLowerCase().contains(keyword.toLowerCase())) {
          matchingItemsList.add(
              MessageCli.OPERATOR_ENTRY.getMessage(
                  matchingOperator.getOperatorName(),
                  matchingOperator.getOperatorCode(),
                  matchingOperator.getLocationName().getFullName()));
        }
      }

      if (matchingItemsList.isEmpty()) { // test this!!!
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
        return;
      } else {
        // the OPERATORS_FOUND message changes depending on number of items in matchingItemList:
        if (matchingItemsList.size() == 1) {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        } else {
          MessageCli.OPERATORS_FOUND.printMessage(
              "are", String.valueOf(matchingItemsList.size()), "s", ":");
        }
        // printing out the matchingItemList:
        for (String itemInMatchList : matchingItemsList) {
          System.out.println(itemInMatchList);
        }
      }
    }
  }

  public void createOperator(
      String operatorName, String location /*how come this is string not Location type??*/) {
    // operatorName must be 3 characters minimum:
    if (operatorName.trim().length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      return;
    }
    /* The user can type in the location in any combination of upper and lower case letters,
    using either the te reo Māori or English name,
    or the location’s abbreviation but Location enum are the only acceptable locations.*/
    if (Location.fromString(location) == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      return;
      // eh ay takeed!!!
    }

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
    Operators operator;

    // test case1:
    for (Operators matchingOperator : listOfOperators) {
      if (matchingOperator
          .getOperatorCode()
          .trim()
          .toLowerCase()
          .contains(operatorId.trim().toLowerCase())) {
        operator = matchingOperator;
        if (operator.isListOfActivitiesEmpty()) { // test this!!!
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
          return;
        }
        if (operator.getListOfActivities().size() == 1) {
          // ACTIVITIES_FOUND("There %s %s matching activit%s found%s"),
          MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
        } else {
          MessageCli.ACTIVITIES_FOUND.printMessage(
              "are", String.valueOf(operator.getListOfActivities().size()), "ies", ":");
        }

        // printing out all the activities in list for operator:
        for (Activity activitiesInActivityList : operator.getListOfActivities()) {
          // String activityAsString = activitiesInActivityList.toString();
          // ("  * %s: [%s/%s] offered by %s"),
          MessageCli.ACTIVITY_ENTRY.printMessage(
              activitiesInActivityList.getActivityName(),
              activitiesInActivityList.getActivityCode(operator),
              activitiesInActivityList.getActivityType(),
              operator.getOperatorName()); // CHANGEEEEEEEEEE
        }
        return;
      }
    }
    MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
    return;
  }

  public void createActivity(String activityName, String activityType, String operatorCode) {
    // min 3 characters:
    activityName = activityName.trim();
    System.out.println(activityName.trim().length());
    if (activityName.trim().length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }

    for (Operators matchingOperator : listOfOperators) { // how to not repeat this
      if (matchingOperator
          .getOperatorCode()
          .trim()
          .toLowerCase()
          .contains(operatorCode.trim().toLowerCase())) {
        int nextActivityNumber = matchingOperator.getListOfActivities().size() + 1;
        Activity newActivity =
            new Activity(activityName, activityType, operatorCode, nextActivityNumber); // continue
        matchingOperator.addActivity(newActivity);

        MessageCli.ACTIVITY_CREATED.printMessage(
            activityName,
            newActivity.getActivityCode(matchingOperator),
            newActivity.getActivityType(),
            matchingOperator.getOperatorName());
        // Successfully created activity '%s' ('%s': '%s') for '%s'.
        return; // what is the impact if this was break?
      }
    }
    MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorCode);
    return;
  }

  public void searchActivities(
      String keyword) { // try again later to make a searchable function to avoid repetition
    // how to implement this? ACTIVITY_NOT_FOUND("Activity not found: '%s' is an invalid activity
    // ID."),
    ArrayList<String> matchingActivities = new ArrayList<>();
    keyword = keyword.trim();

    if (keyword.trim().equals("*")) { // trim first?
      for (Operators operator : listOfOperators) {
        for (Activity activity : operator.getListOfActivities()) {
          matchingActivities.add(
              MessageCli.ACTIVITY_ENTRY.getMessage(
                  activity.getActivityName(),
                  activity.getActivityCode(operator),
                  activity.getActivityType(),
                  operator.getOperatorName()));
        }
      }
    } else {
      for (Operators operator : listOfOperators) {
        for (Activity activity : operator.getListOfActivities()) {
          if (activity.getActivityName().toLowerCase().contains(keyword.toLowerCase())
              || activity.getActivityType().toLowerCase().contains(keyword.toLowerCase())
              || operator
                  .getLocationName()
                  .getFullName()
                  .toLowerCase()
                  .contains(keyword.toLowerCase())
              || operator
                  .getLocationName()
                  .getLocationAbbreviation()
                  .toLowerCase()
                  .contains(keyword.toLowerCase())
              || operator
                  .getOperatorName()
                  .toLowerCase()
                  .contains(keyword.toLowerCase())) { // that last conition keep?
            matchingActivities.add(
                MessageCli.ACTIVITY_ENTRY.getMessage(
                    activity.getActivityName(),
                    activity.getActivityCode(operator),
                    activity.getActivityType(),
                    operator.getOperatorName()));
          }
        }
      }
    }

    if (matchingActivities.isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else {
      if (matchingActivities.size() == 1) {
        MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
      } else {
        MessageCli.ACTIVITIES_FOUND.printMessage(
            "are", String.valueOf(matchingActivities.size()), "ies", ":");
      }
      for (String activity : matchingActivities) {
        System.out.println(activity);
      }
    }
  }

  private Activity thisActivity; // if none it would come up as what?

  public boolean isActivityIdValid(String activityId) {
    // String activityId = activityId.trim();
    // String[] options; //why are these 2 seen as duplicates?

    for (Operators operator : listOfOperators) {
      for (Activity activity : operator.getListOfActivities()) {
        if (activity
            .getActivityCode(operator)
            .toLowerCase()
            .contains(activityId.trim().toLowerCase())) {
          thisActivity = activity;
          return true;
        }
      }
    }

    // invalid activityId:
    return false;
  }

  public void addPublicReview(String activityId, String[] options) {
    if (!(isActivityIdValid(activityId))) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    int nextReviewNumber = thisActivity.getNextReviewNumber();
    String reviewersName = options[0];
    String rating = options[2];
    String reviewComment = options[3];
    String anonymousOrNot = options[1];
    PublicReview newReview =
        new PublicReview(
            activityId,
            nextReviewNumber,
            reviewersName,
            rating,
            reviewComment,
            anonymousOrNot,
            thisActivity);
    // "%s review '%s' added successfully for activity '%s'."
    // Add the new review to the list of reviews for the activity
    thisActivity.addReview(newReview);

    MessageCli.REVIEW_ADDED.printMessage(
        "Public", newReview.getReviewId(), thisActivity.getActivityName());
  }

  public void addPrivateReview(String activityId, String[] options) {
    if (!(isActivityIdValid(activityId))) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }
    //// activityId, nextReviewNumber, reviewersName, rating, reviewComment, email, followUpRequest,
    // thisActivity

    int nextReviewNumber = thisActivity.getNextReviewNumber();
    String reviewersName = options[0];
    String rating = options[2];
    String reviewComment = options[3];
    String email = options[1];
    String followUpRequest = options[4];
    PrivateReview newReview =
        new PrivateReview(
            activityId,
            nextReviewNumber,
            reviewersName,
            rating,
            reviewComment,
            email,
            followUpRequest,
            thisActivity);
    // "%s review '%s' added successfully for activity '%s'."
    // Add the new review to the list of reviews for the activity
    thisActivity.addReview(newReview);

    MessageCli.REVIEW_ADDED.printMessage(
        "Private", newReview.getReviewId(), thisActivity.getActivityName());
  }

  public void addExpertReview(String activityId, String[] options) {
    if (!(isActivityIdValid(activityId))) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    int nextReviewNumber = thisActivity.getNextReviewNumber();
    String reviewersName = options[0];
    String rating = options[1];
    String reviewComment = options[2];
    String wouldRecommend = options[3];
    ExpertReview newReview =
        new ExpertReview(
            activityId,
            nextReviewNumber,
            reviewersName,
            rating,
            reviewComment,
            wouldRecommend,
            thisActivity);

    // Add the new review to the list of reviews for the activity
    thisActivity.addReview(newReview);
    // "%s review '%s' added successfully for activity '%s'."

    MessageCli.REVIEW_ADDED.printMessage(
        "Expert", newReview.getReviewId(), thisActivity.getActivityName());
  }

  public void displayReviews(String activityId) {
    if (!(isActivityIdValid(activityId))) {
      MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
      return;
    }
    if (thisActivity.getListOfReviews().isEmpty()) {
      // REVIEWS_FOUND("There %s %s review%s for activity '%s'."),
      // There are no reviews for activity 'River Rush'.
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", thisActivity.getActivityName());
    } else if (thisActivity.getListOfReviews().size() == 1) {
      // There is 1 review for activity 'Close Encounters of the Lake'.
      MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", thisActivity.getActivityName());
    } else {
      MessageCli.REVIEWS_FOUND.printMessage(
          // There are 2 reviews for activity 'Close Encounters of the Lake'.
          "are",
          String.valueOf(thisActivity.getListOfReviews().size()),
          "s",
          thisActivity.getActivityName());
    }

    // link to display review function
    // Call displayReview for each review in the list
    for (Review review : thisActivity.getListOfReviews()) {
      review.displayReview();
    }
  }

  private Review
      thisReview; // if none it would come up as what? do I need to specify which subclass?

  public boolean isReviewIdValid(String reviewId) {

    for (Operators operator : listOfOperators) {
      for (Activity activity : operator.getListOfActivities()) {
        for (Review review :
            activity.getListOfReviews()) { // do I need to do one loop for each review subclass???
          if (review.getReviewId().toLowerCase().contains(reviewId.trim().toLowerCase())) {
            thisReview = review;
            return true;
          }
        }
      }
    }
    return false;
  }

  // private boolean isItEndorsed; // if here defined as false and then inside becomes true if
  // another method

  // after this is called using this variable would it recognise the true if it was defined inside
  // vs variable false outside?

  public void endorseReview(String reviewId) {
    // checking if reviewId is valid:
    if (!(isReviewIdValid(reviewId))) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }
    // checking if review is of type PublicReview:
    if (!(thisReview instanceof PublicReview)) {
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
      return;
    }
    // since it meets the above conditions, we can endorse the review:
    thisReview.isItEndorsed = true;

    MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {

    // Checking if the review ID is valid.

    if (!(isReviewIdValid(reviewId))) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }
    // Checking that the resolving only happens for private reviews.
    if (!(thisReview instanceof PrivateReview)) {
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
      return;
    }

    // Printing the success message when the review is resolved.
    thisReview.isItResolved = true;
    MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
    thisReview.response = response;
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // checking if reviewId is valid:
    if (!(isReviewIdValid(reviewId))) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }
    // checking if review is of type ExpertReview:
    if (!(thisReview instanceof ExpertReview)) {
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
      return;
    }
    // since it meets the above conditions, we can upload the image:
    thisReview.isItUploded = true;
    thisReview.imageName = imageName;
    listOfImages.add(imageName); // would this work if ket in expert review class?

    String joinedName = String.join(",", listOfImages);
    thisReview.joinedName = joinedName;

    MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
  }

  // public void displayTopActivities() {
  //   //     command displays the top activity in each location based on the average rating of the
  //   //     fpublic and expert reviews (private reviews are not included in this calculation).

  //   // It prints a header for each location, followed by the top activity in that location
  //   // (if there is one). You don’t have to worry about handling ties in the average rating for
  // the
  //   // same location. so what?

  //   if (listOfOperators.isEmpty()) {
  //     for (Location location : Location.values()) {
  //       for (Operators operator : listOfOperators) {
  //         for (Activity activity : operator.getListOfActivities()) {
  //           double averageRating = 0.0;
  //           for (Review review : activity.getListOfReviews()) {

  //             // If a location doesn’t have any activities, or if it doesn’t have any reviewed
  //             // activities,
  //             // then the message is the same: No reviewed activities found in ....
  //             if (listOfOperators.isEmpty()) {
  //               MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
  //             } else if (operator.getListOfActivities().isEmpty()) {
  //               MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
  //             } else if (activity.getListOfReviews().isEmpty()) {
  //               MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
  //             } else {
  //               if (review instanceof PublicReview) {
  //                 averageRating += ((PublicReview) review).getRating();
  //               } else if (review instanceof ExpertReview) {
  //                 averageRating += ((ExpertReview) review).getRating();
  //               }
  //             }
  //           } // correct bracket placement or put this top alone in a review loop?
  //           averageRating /= activity.getListOfReviews().size();

  //           MessageCli.TOP_ACTIVITY.printMessage(
  //               location.getFullName(),
  //               activity.getActivityName(),
  //               String.valueOf((int) (averageRating)));
  //         }
  //       }
  //     }
  //   }
  // }

  public void displayTopActivities() {
    // need a top location for each location so loop through it
    for (Location location : Location.values()) {
      // initialise the top activity and highest rating to avoid null pointer exception
      Activity topActivity = null;
      double highestRating = -1;

      // looping through the list of operators and their activities
      for (Operators operator : listOfOperators) {
        for (Activity activity : operator.getListOfActivities()) {
          // if not looking for the location specified by the loop, skip to the next iteration
          if (operator.getLocationName() != location) {
            continue;
          }

          List<Review> reviews = activity.getListOfReviews();
          // initialise the total and count variables to calculate the average rating
          double total = 0;
          int count = 0;

          for (Review review : reviews) {
            // loop through the reviews and check if they are public or expert and adding their
            // rating and keeping count of them
            if (review instanceof PublicReview) {
              total += ((PublicReview) review).getRating();
              count++;
            } else if (review instanceof ExpertReview) {
              total += ((ExpertReview) review).getRating();
              count++;
            }
          }

          if (count > 0) {
            double avg = total / count;
            if (avg > highestRating) {
              highestRating = avg;
              topActivity = activity;
            }
          }
        }
      }

      if (topActivity == null) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
      } else {
        MessageCli.TOP_ACTIVITY.printMessage(
            location.getFullName(),
            topActivity.getActivityName(),
            String.valueOf((int) highestRating));
      }
    }
  }
}
