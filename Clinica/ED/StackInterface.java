package ED;

public interface StackInterface<E> {

    void push(E item);
    E top();
    E pop();
    boolean isEmpty();
}