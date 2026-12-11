public class Student {
    private final String name;
    private final String[] subjects;
    private final double[] marks;

    public Student(String name, String[] subjects, double[] marks) {
        this.name = name;
        this.subjects = subjects;
        this.marks = marks;
    }

    public double getTotal() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return total;
    }

    public double getAverage() {
        return getTotal() / marks.length;
    }

    public double getHighest() {
        double max = marks[0];
        for (double m : marks) {
            if (m > max) max = m;
        }
        return max;
    }

    public double getLowest() {
        double min = marks[0];
        for (double m : marks) {
            if (m < min) min = m;
        }
        return min;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "O";
        else if (avg >= 80) return "A+";
        else if (avg >= 70) return "A";
        else if (avg >= 60) return "B";
        else if (avg >= 50) return "C";
        else return "F";
    }

    public boolean hasPassed() {
        for (double m : marks) {
            if (m < 40) return false;
        }
        return true;
    }

    public void printReport() {
        System.out.println("\n===== REPORT CARD =====");
        System.out.println("Name: " + name);
        System.out.println("-----------------------");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-15s : %.1f%n", subjects[i], marks[i]);
        }
        System.out.println("-----------------------");
        System.out.printf("Total   : %.1f%n", getTotal());
        System.out.printf("Average : %.2f%n", getAverage());
        System.out.printf("Highest : %.1f%n", getHighest());
        System.out.printf("Lowest  : %.1f%n", getLowest());
        System.out.println("Grade   : " + getGrade());
        System.out.println("Result  : " + (hasPassed() ? "PASS" : "FAIL"));
        System.out.println("=======================");
    }
}
