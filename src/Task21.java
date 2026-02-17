import java.util.*;

public class Task21 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 90);
        scores.put("Mira", 90);
        scores.put("Azat", 80);

        HashMap<Integer, List<String>> inverted = new HashMap<>();

        for (var e : scores.entrySet()) {
            inverted
                    .computeIfAbsent(e.getValue(), k -> new ArrayList<>())
                    .add(e.getKey());
        }

        System.out.println(inverted);
    }
}
