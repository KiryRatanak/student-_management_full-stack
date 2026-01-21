import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class GradeManager {
    private final Map<String, Student> studentMap = new HashMap<>();

    public void addStudent(String id, String name) {
        studentMap.putIfAbsent(id, new Student(id, name));
    }

    public void addGrade(String id, String subject, double grade) {
        if (studentMap.containsKey(id)) {
            studentMap.get(id).addOrUpdateGrade(subject, grade);
        }
    }

    public Collection<Student> getAllStudents() {
        return studentMap.values();
    }

    public void findTopPerformer(String subject) {
        studentMap.values().stream()
                .filter(s -> s.getGrades().containsKey(subject))
                .max(Comparator.comparingDouble(s -> s.getGrades().get(subject)))
                .ifPresentOrElse(
                        s -> System.out.printf("Top in %s: %s (Grade: %.2f)%n",
                                subject, s.getName(), s.getGrades().get(subject)),
                        () -> System.out.println("No records for subject: " + subject)
                );
    }

    public void displayClassStats() {
        if (studentMap.isEmpty()) return;
        DoubleSummaryStatistics stats = studentMap.values().stream()
                .mapToDouble(Student::getAverage)
                .summaryStatistics();

        System.out.println("\n--- CLASS STATISTICS ---");
        System.out.println("Total Students  : " + stats.getCount());
        System.out.printf("Highest Average : %.2f%n", stats.getMax());
        System.out.printf("Lowest Average  : %.2f%n", stats.getMin());
    }

    public List<Student> getBelowThreshold(double threshold) {
        return studentMap.values().stream()
                .filter(s -> s.getAverage() < threshold)
                .collect(Collectors.toList());
    }

    public void importCSV(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Error: File not found at " + file.getAbsolutePath());
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String id = data[0].trim();
                    String name = data[1].trim();
                    String subject = data[2].trim();
                    double grade = Double.parseDouble(data[3].trim());

                    studentMap.putIfAbsent(id, new Student(id, name));
                    studentMap.get(id).addOrUpdateGrade(subject, grade);
                    count++;
                }
            }
            System.out.println("Import successful! Added/Updated " + count + " records.");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}