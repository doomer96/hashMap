import java.util.HashMap;

public class Task5 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();

        System.out.println("Empty before: " + scores.isEmpty());

        scores.put("Aida", 85);
        scores.clear();

        System.out.println("Empty after clear: " + scores.isEmpty());

        // re-insert
        scores.put("Dana", 80);
        scores.put("Mira", 88);
        System.out.println(scores);
    }
}
