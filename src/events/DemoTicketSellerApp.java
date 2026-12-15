package events;

import java.util.ArrayList;

public class DemoTicketSellerApp {

    public static void main(String[] args) {

        Event e1 = new Event("Helene Fischer 12.12.2026", "Schladming", 100);
        Event e2 = new Event("Helene Fischer 11.12.2026", "Schladming", 100);
        Event e3 = new Event("Adventsmarkt", "Graz", 5);

        EventCalender ec = new EventCalender();
        ec.add(e1);
        ec.add(e2);
        ec.add(e3);

        System.out.println("ec.getByTitle(\"Helene Fischer\") = " + ec.getByTitle("Helene Fischer"));
        System.out.println("ec.getByTitle(\"Helene Fischer 12.12.2026\") = " + ec.getByTitle("Helene Fischer 12.12.2026"));

        System.out.println("Events in Schladming");
        ArrayList<Event> eventsInSchladming = ec.getByLocation("Schladming");
        for(Event e : eventsInSchladming) {
            System.out.println(e.toString());
        }


        System.out.println("ec.getDifferentLocations() = " + ec.getDifferentLocations());
        
    }
}
