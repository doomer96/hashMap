import java.util.HashMap;

public class Task17 {
    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        System.out.println("Unique:");
        for (var e : freq.entrySet()) {
            if (e.getValue() == 1)
                System.out.println(e.getKey());
        }

        System.out.println("Duplicates:");
        for (var e : freq.entrySet()) {
            if (e.getValue() > 1)
                System.out.println(e.getKey() + " = " + e.getValue());
        }
    }
}
