package ED;

public class Stack<E> implements StackInterface<E>{
    private Node<E> top;

    public Stack(){
        top = null;
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    @Override
    public void push(E item) {
        Node<E> new_node = new Node<>(item);
        if (isEmpty()) {
            top = new_node;
        } else
            new_node.setNext_node(top);
        top = new_node;
    }

    @Override
    public E top() {
        if (isEmpty()){
            return null;
        }else {
            return top.getData();
        }
    }

    @Override
    public E pop() {
        if(isEmpty()){
            return null;
        }else {
            E delete_node = top.getData();
            top = top.getNext_node();
            return delete_node;
        }
    }
}


