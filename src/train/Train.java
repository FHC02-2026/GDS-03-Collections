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



        return false;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        // TODO: Return the train as text, e.g. [Lok]-[Speisewagen]-[Schlafwagen].
        //       Put each cargo in square brackets, a dash only between two wagons.
        //       An empty train returns "(leeres Gleis)".
        return "";
    }

    // ---------------------------------------------------------------
    // Optional (Zusatz)
    // ---------------------------------------------------------------

    public T get(int index) {
        // TODO: Return the cargo at the given position; the locomotive has index 0.
        //       Start at root and follow the coupling index times.
        //       Throw an IndexOutOfBoundsException if index < 0 or index >= size.
        return null;
    }

    public boolean remove(T data) {
        // TODO: Uncouple the first wagon with this cargo: couple its predecessor to its successor.
        //       Special cases: removing root (root moves on), removing last (predecessor becomes last),
        //       train becomes empty (root and last null). Decrease size; return false if not found.
        return false;
    }
}
