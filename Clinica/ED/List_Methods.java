package ED;

public interface List_Methods<E> {
    void add(E data);

    void add_index(E data,int index);

    E delete(int index);

    E get(int index);

    int size();

    void clear();

    boolean isEmpty();

}
