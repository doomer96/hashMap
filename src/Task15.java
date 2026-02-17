import java.util.HashMap;

public class Task15 {
    public static void main(String[] args) {
        String s = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char result = 0;
        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) {
                result = c;
                break;
            }
        }

        System.out.println(result == 0 ? "None" : result);
    }
}
