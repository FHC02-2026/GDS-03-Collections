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
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public Wagon<T> getNext() {
        return next;
    }

    public void setNext(Wagon<T> next) {
        this.next = next;
    }
}
