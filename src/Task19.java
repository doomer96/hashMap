import java.util.*;

public class Task19 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 55);
        scores.put("Azat", 70);
        scores.put("Dana", 40);

        Iterator<Map.Entry<String, Integer>> it = scores.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 60) {
                it.remove();
            }
        }

        System.out.println(scores);
    }
}
