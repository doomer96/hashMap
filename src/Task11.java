import java.util.HashMap;
import java.util.Map;

public class Task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Mira", 90);
        scores.put("Azat", 90);

        int max = Integer.MIN_VALUE;

        for (int score : scores.values()) {
            if (score > max) {
                max = score;
            }
        }

        System.out.println("Max score: " + max);
        System.out.println("Who has it:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() == max) {
                System.out.println(entry.getKey());
            }
        }
    }
}
