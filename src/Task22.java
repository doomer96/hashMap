import java.util.*;

public class Task22 {
    public static void main(String[] args) {
        String[] words = {"java", "map", "java", "hash", "map", "java"};
        HashMap<String, Integer> freq = new HashMap<>();

        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(freq.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println(list.get(0));
        System.out.println(list.get(1));
    }
}

