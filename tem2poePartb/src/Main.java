import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Housing> students = new ArrayList<>();

        System.out.println("**********************************");
        System.out.println("ACCOMMODATION CHECKER");
        System.out.println("**********************************");

        boolean addingStudents = true;

        while (addingStudents) {

            System.out.println("\nEnter student name: ");
            String studentName = scanner.nextLine();

            System.out.println("Enter distance traveled to school (in units ): ");
            double distance = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter travel time to school:(in minutes) ");
            String travelTime = scanner.nextLine();

            Housing student = new Housing(studentName, distance, travelTime);
            student.Calculations();
            student.enterExpenses();
            student.showExpenses();

            students.add(student);


            System.out.println("\nAdd another student? (yes/no): ");
            String answer = scanner.nextLine();
            if (!answer.equalsIgnoreCase("yes")) {
                addingStudents = false;
            }
        }


        Housing farthestStudent = null;
        double maxDistance = 0;
        for (Housing student : students) {
            if (student.getDistance() > maxDistance) {
                maxDistance = student.getDistance();
                farthestStudent = student;
            }
        }

        // Print result
        if (farthestStudent != null) {
            System.out.println(" Student with the longest distance:");
            System.out.println("Name: " + farthestStudent.getStudentName());
            System.out.println("Distance: " + farthestStudent.getDistance() + " km");
            if (farthestStudent.checkAccommodationEligibility()) {
                System.out.println(" This student qualifies for accommodation based on expenses.");
            } else {
                System.out.println("This student does not qualify for accommodation based on expenses.");
            }
        }
    }
}
