import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        String series;// store user input
        int ageRestriction = 2;

        while (running) {
            // Show menu first
            System.out.println("\nPlease select one of the following options:");
            System.out.println("1 - Show menu again");
            System.out.println("2 - Capture a new series");
            System.out.println("3 - Search for a series");
            System.out.println("4 - Update series age restriction");
            System.out.println("5 - Delete a series");
            System.out.println("6 - Exit application");

            // Ask for choice
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clean the board (remove leftover newline)

            // Handle choice
            switch (choice) {
                case 1:
                    System.out.println("2 - Capture a new series");
                    System.out.println("3 - Search for a series");
                    System.out.println("4 - Update series age restriction");
                    System.out.println("5 - Delete a series");
                    System.out.println("6 - Exit application");


                    break;

                case 2:
                    System.out.print("Enter a new series: ");
                    series = scanner.nextLine();
                    System.out.println("Series captured: " + series);

                    break;

                case 3:
                    System.out.print("Search for a series: ");
                    series = scanner.nextLine();
                    System.out.println("Searching for: " + series);
                    break;

                case 4:
                    System.out.print("Enter new age restriction: ");
                    ageRestriction = scanner.nextInt();
                    scanner.nextLine(); // clean the board
                    while (ageRestriction>2) {
                        if (ageRestriction <= 18) {
                            return;
                        } else {
                            System.out.println("Dont  meet the age restriction");
                        }}
                            System.out.println("Age restriction updated to: " + ageRestriction);

                    break;

                        case 5:
                            System.out.print("Enter series to delete: ");
                            series = scanner.nextLine();
                            System.out.println("Series deleted: " + series);
                            break;

                        case 6:
                            System.out.println("Exiting application... Goodbye!");
                            running = false;
                            break;

                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
            }


        }
    }
