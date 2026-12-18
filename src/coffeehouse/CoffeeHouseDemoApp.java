package coffeehouse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CoffeeHouseDemoApp {
    public static void main(String[] args) {

        ArrayList<Drink> soldDrinks = new ArrayList<>();

        soldDrinks.add(new Drink("Espresso", 1.2, false, 0, "small"));
        soldDrinks.add(new Drink("Melange", 1.4, true, 4, "small"));
        soldDrinks.add(new Drink("Espresso", 1.2, true, 0, "small"));
        soldDrinks.add(new Drink("Espresso", 1.8, false, 0, "large"));
        soldDrinks.add(new Drink("Espresso", 1.6, false, 0, "medium"));
        soldDrinks.add(new Drink("Espresso", 1.6, false, 0, "medium"));
        soldDrinks.add(new Drink("Espresso", 1.6, false, 0, "medium"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "large"));
        soldDrinks.add(new Drink("Melange", 1.9, false, 0, "x-large"));

        System.out.println("Verkaufte Getränke = " + soldDrinks.size());

        System.out.println("---- printing all with for-i");
        for (int i = 0; i < soldDrinks.size(); i++) {
            System.out.println(soldDrinks.get(i).toString());
        }

        for (Drink d : soldDrinks) {
            System.out.println(d.toString());
        }

        // count of sold "Espressos"
        System.out.println("Count of Espresso");
        int counter = 0;
        for (Drink d : soldDrinks) {
            if (d.getName().equals("Espresso"))  {
                counter++;
            }
        }
        /*
        for (int i = 0; i < soldDrinks.size(); i++) {
            Drink d = soldDrinks.get(i);
            if (d.getName().equals("Espresso"))  {
                counter++;
            }
        }
         */

        System.out.println("Espresso: " + counter);

        // average sold price
        System.out.println("Durchschnittlicher Verkaufspreis");
        double totalPrice = 0;
        for (Drink d : soldDrinks) {
            totalPrice += d.getPrice();
        }
        System.out.println("totalPrice / soldDrinks.size() = " + totalPrice / soldDrinks.size());


        // alle unterschiedlichen ausgeben, unterschied ist nach "name und größe"
        System.out.println("---- unique elements");
        ArrayList<String> uniqueNameSizeElements = new ArrayList<>();
        for (Drink d : soldDrinks) {
            String uniqueName = d.getName() + "-" + d.getSize();
            if (!uniqueNameSizeElements.contains(uniqueName)) {
                uniqueNameSizeElements.add(uniqueName);
            }
        }
        System.out.println("uniqueNameSizeElements = " + uniqueNameSizeElements);

        System.out.println("---- unique elements with sets");
        HashSet<String> uniqueNameSizeElementsWithSet = new HashSet<>();
        for (Drink d : soldDrinks) {
            String uniqueName = d.getName() + "-" + d.getSize();
            uniqueNameSizeElementsWithSet.add(uniqueName);
        }
        System.out.println("uniqueNameSizeElements = " + uniqueNameSizeElementsWithSet);

        HashSet<Drink> drinkHashSet = new HashSet<>();
        drinkHashSet.addAll(soldDrinks);
        System.out.println(drinkHashSet);

        // gruppierung nach größe
        // small: 3
        // large: 7
        // medium: 3
        System.out.println("group by size");
        HashMap<String, Integer> groupBySize = new HashMap<>();     // hilfsvariable
        for (Drink d : soldDrinks) {                                // iterieren
            if (groupBySize.containsKey(d.getSize())) {             // gibt es zum key, schon einen wert
                int currentValue = groupBySize.get(d.getSize());    // wert auslesen
                currentValue++;                                     // manipulieren
                groupBySize.put(d.getSize(), currentValue);         // wert ablegen
            }
            else {                                                  // nein, key gibt es noch nicht
                groupBySize.put(d.getSize(), 1);                    // mit startwert ablegen
            }
        }
        System.out.println("groupBySize = " + groupBySize);


    }
}
