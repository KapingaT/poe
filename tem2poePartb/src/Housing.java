import java.util.ArrayList;
import java.util.Scanner;

public class Housing extends Accomodation {
    private ArrayList<String> expenses = new ArrayList<>();
    private double totalTransport = 0;
    private double totalSchool = 0;

    public Housing(String studentName, double distance, String travelTime) {
        super(studentName, distance, travelTime);
    }

    public void addExpense(String expenseType, double amount) {
        expenses.add(expenseType + " - R" + amount);

        if (expenseType.equalsIgnoreCase("Transport")) {
            totalTransport += amount;
        } else if (expenseType.equalsIgnoreCase("School") || expenseType.equalsIgnoreCase("Textbooks") || expenseType.equalsIgnoreCase("Food")) {
            totalSchool += amount;
        }
    }

    public void Calculations() {
        Scanner scanner = new Scanner(System.in);

        while (getDistance() <= 23) {
            System.out.print(getStudentName() + ", enter your distance from campus (in units): ");
            double newDistance = scanner.nextDouble();
            setDistance(newDistance);
            scanner.nextLine();
        }

        System.out.println("you stand a chance to win free housing" + getStudentName());
    }

    public void enterExpenses() {
        Scanner scanner = new Scanner(System.in);
        String[] expenseTypes = {"Food", "Transport", "Textbooks"};

        for (String type : expenseTypes) {
            System.out.print("Enter your expenses :R " + type );
            double amount = scanner.nextDouble();
            scanner.nextLine();
            addExpense(type, amount);
        }
    }

    public void showExpenses() {
        System.out.println( getStudentName() + "'s recorded expenses:");
        for (String e : expenses) {
            System.out.println("- " + e);
        }
        System.out.println("Total School Expenses (Food + Textbooks): R" + totalSchool);
        System.out.println("Total Transport Expenses: R" + totalTransport);
    }

    public boolean checkAccommodationEligibility() {
        return totalSchool > totalTransport;
    }
}
