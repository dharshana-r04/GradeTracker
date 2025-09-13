import java.util.*;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine();  // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter student score: ");
            int score = scanner.nextInt();
            scanner.nextLine();

            students.add(new Student(name, score));
        }

        int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (Student s : students) {
            int sc = s.getScore();
            sum += sc;
            max = Math.max(max, sc);
            min = Math.min(min, sc);
        }

        double average = students.isEmpty() ? 0 : (double) sum / students.size();

        System.out.println("\n--- Summary Report ---");
        for (Student s : students) {
            System.out.printf("%s: Score = %d, Grade = %s%n", 
                   s.getName(), s.getScore(), s.getGrade());

        }
        System.out.printf("\nAverage Score: %.2f\nHighest Score: %d\nLowest Score: %d%n",
                          average, max, min);

        scanner.close();
    }
}
