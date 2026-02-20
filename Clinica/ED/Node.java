package ED;

public class Node<E>{
    protected E data;
    protected Node<E> next_node;

    public Node(E data){
        this.data = data;
        this.next_node = null;
    }

    public Node(E data,Node<E> next_node){
        this.data = data;
        this.next_node = next_node;
    }

    public E getData(){
        return data;
    }

    public void setData(E data){
        this.data = data;
    }

    public Node<E> getNext_node(){
        return next_node;
    }

    public void setNext_node(Node<E> next_node){
        this.next_node = next_node;
    }
}

