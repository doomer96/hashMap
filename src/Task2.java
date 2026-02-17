
import java.util.HashMap;

public class Task2 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);

        System.out.println("Aida: " + scores.get("Aida"));
        System.out.println("Mira: " + scores.get("Mira"));

        if (scores.containsKey("Mira")) {
            System.out.println("Mira found");
        } else {
            System.out.println("Mira not found");
        }
    }
}
