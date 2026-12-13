import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {

    public static void main(String[] args) {

        String str = "This is the given string";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toLowerCase().toCharArray()) {
            if (Character.isLetter(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}