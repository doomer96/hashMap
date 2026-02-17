import java.util.HashMap;

public class Task7 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);

        scores.putIfAbsent("Aida", 90); // не изменит
        scores.putIfAbsent("Mira", 88); // добавит

        System.out.println(scores);
    }
}
