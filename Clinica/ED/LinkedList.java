package ED;

public class LinkedList<E> implements List_Methods<E>{
    private Node<E> first_node;
    private int node_quatity;

    public LinkedList(){
        this.first_node = null;
        this.node_quatity = 0;
    }

    @Override
    public void add(E data) {
        Node<E> new_node = new Node<>(data);
        if(isEmpty()){
            first_node = new_node;
        }else {
            Node<E> cursor = first_node;
            while(cursor.getNext_node() != null){
                cursor = cursor.getNext_node();
            }
            cursor.setNext_node(new_node);

        }
        node_quatity++;
    }

    @Override
    public void add_index(E data, int index) {
        if(index >= 0 && index <= node_quatity){
            if(index == 0){
                first_node = new Node<E>(data,first_node);
            } else if (index == node_quatity) {

            } else{
                Node<E> cursor = first_node;
                for(int i = 0; i < index - 1; i++){
                    cursor = cursor.getNext_node();
                }
                Node<E> new_node = new Node<>(data);
                new_node.setNext_node(cursor.getNext_node());
                cursor.setNext_node(new_node);
            }
            node_quatity++;
        }else {
            throw new UnsupportedOperationException("Index out of range");
        }
    }

    @Override
    public E delete(int index) {
        if(index >= 0 && index <= node_quatity){
            Node<E> deleted_node;
            if(index == 0){
                deleted_node = first_node;
                first_node = first_node.getNext_node();
            } else{
                Node<E> cursor = first_node;
                for(int i = 0; i < index - 1; i++){
                    cursor = cursor.getNext_node();
                }
                deleted_node = cursor.getNext_node();
                cursor.setNext_node(deleted_node.getNext_node());
            }
            node_quatity--;
            return deleted_node.getData();
        }else {
            throw new UnsupportedOperationException("Index out of range");
        }
    }

    @Override
    public E get(int index) {
        if(index >= 0 && index <= node_quatity){
            Node<E> cursor = first_node;
            for(int i = 0; i < index; i++){
                cursor = cursor.getNext_node();
            }
            return cursor.getData();
        }else {
            throw new UnsupportedOperationException("Index out of range");
        }
    }



    @Override
    public void clear() {
        first_node = null;
    }

    @Override
    public int size() {
        return node_quatity;
    }

    @Override
    public boolean isEmpty() {
        return node_quatity == 0;
    }
}

