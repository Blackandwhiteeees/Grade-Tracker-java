import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] scores = new int[6];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score for student " + (i + 1) + ": ");
            scores[i] = input.nextInt();
        }
        input.close();

        GradePrinter.printGrades(scores);
    }
}

class GradePrinter {
    public static void printGrades(int[] scores) {
        System.out.println();
        System.out.println("=== Student Scores ===");
        System.out.printf("%-10s %5s%n", "Student", "Score");
        System.out.println("----------------");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%-10d %5d%n", i + 1, scores[i]);
        }
    }
}