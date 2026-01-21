import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;

@Data
@RequiredArgsConstructor
public class Student {
    @NonNull private String id;
    @NonNull private String name;

    private final Map<String, Double> grades = new HashMap<>();

    public void addOrUpdateGrade(String subject, double grade) {
        grades.put(subject, grade);
    }

    public double getAverage() {
        return grades.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }
}