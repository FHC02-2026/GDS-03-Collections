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
        // TODO: Create a new wagon with the given cargo and couple it at the end.
        //       Empty train: root and last both point to the new wagon.
        //       Otherwise: last.setNext(newWagon), then last = newWagon. Increase size in both cases.
    }

    public boolean contains(T data) {
        // TODO: Traverse the train from root (current = current.getNext()) and compare each cargo.
        //       Use equals (or Objects.equals), not ==. Return true as soon as a match is found.
        //       Return false if the end of the train (null) is reached without a match.
        return false;
    }

    public int size() {
        // TODO: Return the number of wagons.
        //       add() (and remove()) keep the attribute size up to date.
        return 0;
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
