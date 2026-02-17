import java.util.HashMap;

public class Task18 {
    public static void main(String[] args) {
        HashMap<String, Integer> m1 = new HashMap<>();
        HashMap<String, Integer> m2 = new HashMap<>();

        m1.put("A", 1);
        m1.put("B", 2);

        m2.put("B", 2);
        m2.put("A", 1);

        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
    }
}
