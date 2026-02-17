import java.util.HashMap;

public class Task20 {
    public static void main(String[] args) {
        HashMap<String, Integer> s1 = new HashMap<>();
        s1.put("Aida", 40);
        s1.put("Azat", 35);
        s1.put("Dana", 50);

        HashMap<String, Integer> s2 = new HashMap<>();
        s2.put("Azat", 10);
        s2.put("Dana", 5);
        s2.put("Mira", 45);

        for (var e : s2.entrySet()) {
            s1.merge(e.getKey(), e.getValue(), Integer::sum);
        }

        System.out.println(s1);
    }
}
