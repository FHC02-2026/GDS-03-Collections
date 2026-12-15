package events;


import java.util.ArrayList;

public class EventCalender {

    private ArrayList<Event> events = new ArrayList<>();

    public EventCalender () {
        events = new ArrayList<Event>();
    }

    public void add(Event e) {
        events.add(e);
    }

    public Event getByTitle(String title) {
        for (int i = 0; i < events.size(); i++) {

            if (events.get(i).getTitle().equals(title)) {
                return events.get(i);
            }
        }
        // wenn wir hier herkommen, dann haben wir keines gefunden
        return null;
    }

    public Event getByTitle2(String title) {
        for (Event e : events) {
            if (e.getTitle().equals(title)) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Event> getByLocation(String location){
        ArrayList<Event> results = new ArrayList<>(); // Ergebnisliste

        for (int i = 0; i < events.size(); i++) {

            Event current = events.get(i); // ein Element zwischen speichern
            if (current.getLocation().equals(location)) {
                results.add(current);
            }
        }
        return results;
    }

    public ArrayList<String> getDifferentLocations(){
        ArrayList<String> locations = new ArrayList<>();

        for (Event e : events ){
            if (!locations.contains(e.getLocation())) {
                locations.add(e.getLocation());
            }
        }

        return locations;
    }
}
