package train;
/**
 * A single wagon of Sheldon's train (a node of a singly linked list).
 *
 * @param <T> type of the cargo (data) the wagon carries
 */
public class Wagon<T> {

    private T data;          // the cargo of this wagon
    private Wagon<T> next;   // the coupling to the next wagon (null = end of train)

    public Wagon(T data) {
        // TODO: Store the given cargo in the attribute data.
        //       A new wagon is not coupled to anything yet, so next stays null.
    }

    public T getData() {
        // TODO: Return the cargo of this wagon.
        return null;
    }

    public Wagon<T> getNext() {
        // TODO: Return the wagon coupled behind this one.
        //       Returns null if this is the last wagon.
        return null;
    }

    public void setNext(Wagon<T> next) {
        // TODO: Couple the given wagon behind this one.
        //       Passing null uncouples the wagon behind.
    }
}
