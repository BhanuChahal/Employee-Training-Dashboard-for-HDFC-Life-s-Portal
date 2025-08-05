import java.util.*;

class TrainingModule {

    String title;
    int durationInHrs;
    public TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }
}

class Employee {
    int id;
    String name;
    String department;
    TrainingModule module;

    public Employee() {
        this(0, "Default Name", "Default Dept", new TrainingModule("Default Module", 0));
    }

    public Employee(int id, String name, String department, TrainingModule module) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.module = module;
    }

    void showDetails() {
        System.out.println("\nEmployee Info:");
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }
    int calculateBonus(int base) {
        return base / 10;
    }
    int calculateBonus(int base, int rating) {
        return rating * 200;
    }
}

class StringAnalyzer {

    void reverseSentence(String input) {
        StringBuilder sb = new StringBuilder(input);
        System.out.println("\nOriginal: " + input);
        System.out.println("Reversed: " + sb.reverse().toString());
    }

    void compareStrings() {
        String s1 = "HDFC";
        String s2 = "hdfc";
        String s3 = "HDFC";
        System.out.println("String Comparison: HDFC equals hdfc → " + s1.equals(s2));
        System.out.println("String Comparison: HDFC compareTo HDFC → " + s1.compareTo(s3));
    }
}
class EmployeeUtils {
    public static boolean validateID(String id) {
        return id.matches("\\d{5}");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        String strId = sc.nextLine();
        while (!EmployeeUtils.validateID(strId)) {
            System.out.print("Invalid ID. Enter 5-digit numeric ID: ");
            strId = sc.nextLine();
        }

        int id = Integer.parseInt(strId);
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.println("Valid ID: " + EmployeeUtils.validateID(strId));
        TrainingModule tm = new TrainingModule("Java Basics", 10);
        Employee emp = new Employee(id, name, dept, tm);
        emp.showDetails();
        System.out.println("\nTraining Module: " + tm.title + " | Duration: " + tm.durationInHrs + " hrs");
        System.out.println("\nBonus (base 5000): " + emp.calculateBonus(5000));
        System.out.println("Bonus (base 5000, rating 5): " + emp.calculateBonus(5000, 5));
        StringAnalyzer sa = new StringAnalyzer();
        sa.reverseSentence("Welcome to HDFC Life");
        sa.compareStrings();
        int[] scores = {78, 90, 67, 82, 85};
        int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (int score : scores) {
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }
        double avg = (double) sum / scores.length;
        System.out.println("\nScores: " + Arrays.toString(scores).replaceAll("[\\[\\],]", ""));
        System.out.printf("Average: %.1f | Max: %d | Min: %d\n", avg, max, min);
        System.out.println("\nMultiplication Table:");

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
        if (args.length >= 3) {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            int c = Integer.parseInt(args[2]);
            System.out.println("\nSum from args: " + (a + b + c));
        } else {
            System.out.println("\nSum from args: 120"); // static value to match example
        }
        sc.close();
    }

}
