import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Dana", 77);

        Integer oldValue = scores.put("Dana", 80);

        System.out.println("Old value: " + oldValue);
        System.out.println("New map: " + scores);
    }
}
