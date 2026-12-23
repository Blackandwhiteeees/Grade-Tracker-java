import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = new String[6];
        int[] scores = new int[6];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter score for " + names[i] + ": ");
            int score = input.nextInt();
            input.nextLine(); // clears the leftover Enter

            while (score < 0 || score > 99) {
                System.out.print("Score must be 0 to 99. Try again: ");
                score = input.nextInt();
                input.nextLine();
            }

            scores[i] = score;
        }
        input.close();

        GradePrinter.printGrades(names, scores);
    }
}

class GradePrinter {
    public static void printGrades(String[] names, int[] scores) {
        System.out.println();
        System.out.println("=== Student Scores ===");
        System.out.printf("%-20s %5s%n", "Name", "Score");
        System.out.println("--------------------------");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%-20s %5d%n", names[i], scores[i]);
        }
    }
}