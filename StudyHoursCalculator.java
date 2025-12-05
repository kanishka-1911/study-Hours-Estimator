import java.util.Scanner;

public class StudyHoursCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float sleepingHrs = 0, workHrs = 0, weekdayRelax = 0, weekendRelax = 0;
        float weekdayAvail = 0, weekendAvail = 0, totalAvail = 0;

        boolean dataEntered = false;
        int choice;

        while (true) {
            System.out.println("\n===== ⌛Study Hours Calculator =====");
            System.out.println("1.Enter Daily Schedule");
            System.out.println("2.View Study Hours Summary");
            System.out.println("3.Clear Data");
            System.out.println("4.Exit");
            System.out.print("\nChoose an option: ");
            choice = sc.nextInt();

            switch (choice) {

                // Option 1: Enter data
                case 1:
                    System.out.println("\n--- Enter Your Daily Schedule ---");

                    sleepingHrs = validateInput(sc, "How many hours do you sleep everyday?");
                    workHrs = validateInput(sc, "How many hours do you work everyday?");
                    weekdayRelax = validateInput(sc, "Relaxation hours needed on weekdays?");
                    weekendRelax = validateInput(sc, "Relaxation hours needed on weekends?");

                    weekdayAvail = 24 - sleepingHrs - workHrs - weekdayRelax - 3;
                    weekendAvail = 24 - sleepingHrs - weekendRelax - 3;

                    totalAvail = (weekdayAvail * 5) + (weekendAvail * 2);
                    dataEntered = true;

                    System.out.println("\n Data saved successfully!");
                    break;

                // Option 2:Summarise
                case 2:
                    if (!dataEntered) {
                        System.out.println("\nNo data entered yet!Choose option 1 first.");
                        break;
                    }

                    System.out.println("\n===== ⏱️Study Hours Summary ====="); 
                    System.out.println("Study hours per weekday: " + weekdayAvail);
                    System.out.println("Study hours per weekend day: " + weekendAvail);
                    System.out.println("Total study hours per week: " + totalAvail);
                    System.out.println("\nFeedback: " + getMsg(totalAvail));
                    break;

                // option 3 : clear data
                case 3:
                    if (!dataEntered) {
                        System.out.println("\nNo data to clear yet!Choose option 1.");
                        break;
                    }
                    sleepingHrs = workHrs = weekdayRelax = weekendRelax = 0;
                    weekdayAvail = weekendAvail = totalAvail = 0;
                    dataEntered = false;
                    System.out.println("\n✔️Data cleared successfully!");
                    break;

                // option 4: exit
                case 4:
                    System.out.println("\nThank you for using Study Hours Calculator!");
                    System.out.println("Stay productive and keep learning!");
                    sc.close();
                    return;

                default:
                    System.out.println("\nInvalid choice. Please choose 1–4.");
            }
        }
    }

    // Method to validate input
    public static float validateInput(Scanner sc, String msg) {
        float value;
        while (true) {
            System.out.println(msg);
            value = sc.nextFloat();
            if (value >= 0 && value <= 24) {
                return value;
            } else {
                System.out.println("Invalid input! Hours should be from 1-24");
            }
        }
    }

    // Feedback message
    public static String getMsg(float hours) {
        if (hours >= 30) {
            return "Great! You have strong weekly study potential!";
        } else if (hours >= 15) {
            return "Good balance.You can increase weekday focus for better results.";
        } else {
            return "Try to increase your study time.";
        }
    }
}

