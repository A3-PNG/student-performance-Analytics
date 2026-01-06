import java.util.Scanner;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        int total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter score for student " + i + ": ");
            int score = scanner.nextInt();

            total = total + score;

            if (score < 50) {                    // if/else change
                System.out.println("Status: Fail");
            } else if (score >= 85) {            // if/else change
                System.out.println("Status: Excellent");
            } else {                             // if/else change
                System.out.println("Status: Pass");
            }
        }

        double average = (double) total / n;
        System.out.println("Class Average = " + average);

        scanner.close();
    }
}