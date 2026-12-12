package train;

/**
 * Test class for Sheldon's train.
 */
public class TrainDemo {

    public static void main(String[] args) {
        Train<String> zug = new Train<>();
        System.out.println(zug);
        System.out.println("Laenge: " + zug.size());

        zug.add("Lok");
        zug.add("Speisewagen");
        zug.add("Schlafwagen");
        zug.add("Postwagen");
        System.out.println(zug.toString());
        System.out.println("Laenge: " + zug.size());

        System.out.println("Speisewagen im Zug: " + zug.contains("Speisewagen"));
        System.out.println("Kohlewagen im Zug: " + zug.contains("Kohlewagen"));

        // Gueterzug (Tonnen)
        Train<Integer> gueter = new Train<>();
        gueter.add(12);
        gueter.add(30);
        gueter.add(8);
        System.out.println(gueter);
        System.out.println("30 Tonnen im Zug: " + gueter.contains(30));

        // Zusatz: get
        System.out.println("Wagon 0: " + zug.get(0));
        System.out.println("Wagon 3: " + zug.get(3));

        // Zusatz: remove
        zug.remove("Speisewagen");
        System.out.println(zug);
        zug.remove("Postwagen");
        zug.add("Kohlewagen");
        System.out.println(zug);
        zug.remove("Lok");
        System.out.println(zug);
        System.out.println("Laenge: " + zug.size());
    }
}
