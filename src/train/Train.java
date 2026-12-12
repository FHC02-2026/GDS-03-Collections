package train;
/**
 * Sheldon's train: a generic singly linked list built from Wagon objects.
 * root is the locomotive (first wagon), last is the last wagon.
 *
 * @param <T> type of the cargo stored in the wagons
 */
public class Train<T> {

    private Wagon<T> root;   // the locomotive (first wagon), null if the train is empty
    private Wagon<T> last;   // the last wagon, null if the train is empty
    private int size;        // number of wagons

    // A new train is empty: root and last are null, size is 0 (default values).

    public void add(T data) {
        Wagon newWagon = new Wagon(data);

        if (root == null) {
            root = newWagon;
            last = newWagon;
            newWagon.setNext(null);
        }
        else {
            last.setNext(newWagon);
            last = newWagon;
            last.setNext(null);
        }
        size++;
    }

    public boolean contains(T data) {
        Wagon current = root;

        while (current != null) {
            if (current.getData() == data)
                return true; // juhu, gefunden

            // oh nein, muss weiter gehen
            current = current.getNext();
        }
        return false;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        String result = "";
        if (root == null)
            return "[leeres Gleis]";

        Wagon<T> current = root;
        while (current != null) {
            result = result + "[" + current.getData() + "]";
            if (current.getNext() != null) {
                result += "-";
            }
            current = current.getNext();
        }
        return result;
    }

    // ---------------------------------------------------------------
    // Optional (Zusatz)
    // ---------------------------------------------------------------

    public T get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index existiert nicht");
            return null;
        }
        Wagon<T> current = root;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }

    public boolean remove(T data) {
        Wagon<T> previous = null;
        Wagon<T> current = root;

        // Wagon mit der Ladung suchen, Vorgaenger merken
        while (current != null && !current.getData().equals(data)) {
            previous = current;
            current = current.getNext();
        }

        // nicht gefunden
        if (current == null) {
            return false;
        }

        if (previous == null) {
            // Lok wird abgekuppelt: root wandert zum naechsten Wagon
            root = current.getNext();
        } else {
            // Vorgaenger direkt mit dem Nachfolger verkuppeln
            previous.setNext(current.getNext());
        }

        // letzter Wagon wird abgekuppelt: Vorgaenger wird zum neuen last
        // (ist der Zug leer, ist previous null und damit auch last null)
        if (current == last) {
            last = previous;
        }

        current.setNext(null);
        size--;
        return true;
    }
}
