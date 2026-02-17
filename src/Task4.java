import java.util.HashMap;

public class Task4 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Azat", 92);

        System.out.println("Removed Azat: " + (scores.remove("Azat") != null));
        System.out.println("Removed NonExisting: " + (scores.remove("NonExisting") != null));
    }
}
