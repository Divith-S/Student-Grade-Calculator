import java.util.Scanner;

public class Main {

    private static double readMark(Scanner sc, String subject) {
        while (true) {
            System.out.print("Enter marks for " + subject + " (0-100): ");
            if (sc.hasNextDouble()) {
                double mark = sc.nextDouble();
                if (mark >= 0 && mark <= 100) {
                    return mark;
                }
                System.out.println("Marks must be between 0 and 100. Try again.");
            } else {
                System.out.println("That's not a number. Try again.");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        System.out.print("Student name: ");
        String name = sc.nextLine();

        int count;
        while (true) {
            System.out.print("Number of subjects: ");
            if (sc.hasNextInt()) {
                count = sc.nextInt();
                if (count > 0) break;
            } else {
                sc.next();
            }
            System.out.println("Please enter a positive whole number.");
        }
        sc.nextLine(); // clear leftover newline

        String[] subjects = new String[count];
        double[] marks = new double[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Subject " + (i + 1) + " name: ");
            subjects[i] = sc.nextLine();
            marks[i] = readMark(sc, subjects[i]);
            sc.nextLine(); // clear leftover newline
        }

        Student student = new Student(name, subjects, marks);
        student.printReport();
        sc.close();
    }
}
