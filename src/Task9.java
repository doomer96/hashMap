import java.util.HashMap;
import java.util.Map;

public class Task9 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Mira", 88);

        System.out.println("Keys:");
        for (String key : scores.keySet()) {
            System.out.println(key);
        }

        System.out.println("Values:");
        for (int value : scores.values()) {
            System.out.println(value);
        }

        System.out.println("Entries:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
