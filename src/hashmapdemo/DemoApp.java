package hashmapdemo;

import java.util.HashMap;

public class DemoApp {

    public static void main(String[] args) {
        HashMap<String, String> dictionary = new HashMap<>();
        
        dictionary.put("Baum", "tree");
        dictionary.put("Hallo", "hello");
        dictionary.put("Wasser", "water");
        dictionary.put("Hund", "dog");
        dictionary.put("Baum", "oak");

        System.out.println("dictionary.get(\"hallo\") = " + dictionary.get("hallo")); // case sensitive
        System.out.println("dictionary.get(\"Baum\") = " + dictionary.get("Baum"));
        System.out.println("dictionary.get(\"Katze\") = " + dictionary.get("Katze"));

        for (String element : dictionary.keySet()) {
            System.out.println(element + "->" + dictionary.get(element));
        }
    }
}
