import java.util.HashMap;

public class Task6 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);

        int result = scores.getOrDefault("Mira", -1);
        if (result == -1) {
            System.out.println("Mira not found");
        }

        System.out.println("Aida: " + scores.getOrDefault("Aida", -1));
        System.out.println("Dana: " + scores.getOrDefault("Dana", -1));
    }
}
