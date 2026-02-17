import java.util.HashMap;

public class Task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);

        boolean replaced = scores.replace("Aida", 85, 86);
        System.out.println("Conditional replace: " + replaced);

        scores.replace("Aida", 91); // без условия
        scores.replace("Dana", 80); // ключа нет

        System.out.println(scores);
    }
}
