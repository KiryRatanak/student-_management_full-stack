import java.util.Scanner;

public class App {
    private static final GradeManager manager = new GradeManager();
    private static final Scanner sc = new Scanner(System.in);

    static void main() {
        while (true) {
            System.out.println("\n1. Add/Update Student & Grade  2. View Table Report");
            System.out.println("3. Find Top Performer          4. Class Statistics");
            System.out.println("5. List Below Threshold        6. Import CSV File  7. Exit");
            System.out.print("Action: ");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("ID: "); String id = sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Subject: "); String sub = sc.nextLine();
                        System.out.print("Grade: "); double g = Double.parseDouble(sc.nextLine());
                        manager.addStudent(id, name);
                        manager.addGrade(id, sub, g);
                    }
                    case "2" -> printTable(manager.getAllStudents(), "STUDENT REPORT");
                    case "3" -> {
                        System.out.print("Enter Subject: ");
                        manager.findTopPerformer(sc.nextLine());
                    }
                    case "4" -> manager.displayClassStats();
                    case "5" -> {
                        System.out.print("Threshold: ");
                        double t = Double.parseDouble(sc.nextLine());
                        printTable(manager.getBelowThreshold(t), "FAILING STUDENTS");
                    }
                    case "6" -> {
                        System.out.print("Enter Filename (e.g., data.csv): ");
                        manager.importCSV(sc.nextLine());
                    }
                    case "7" -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printTable(java.util.Collection<Student> list, String title) {
        System.out.println("\n--- " + title + " ---");
        System.out.printf("%-5s | %-12s | %-12s | %-6s | %-7s%n", "ID", "NAME", "SUBJECT", "GRADE", "AVG");
        System.out.println("-".repeat(55));
        for (Student s : list) {
            for (var entry : s.getGrades().entrySet()) {
                System.out.printf("%-5s | %-12s | %-12s | %-6.1f | %-7.1f%n",
                        s.getId(), s.getName(), entry.getKey(), entry.getValue(), s.getAverage());
            }
        }
    }
}