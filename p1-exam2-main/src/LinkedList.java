/**
 * Implementación simple de una Lista Doblemente Enlazada
 */

public class LinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;
    
    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    // Añade al final. Devuelve true si se añadió.
    public boolean add(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = tail = node;
        } else {
            tail.setNext(node);
            node.setPrev(tail);
            tail = node;
        }
        size++;
        return true;
    }
    
    // Añade al principio.
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        size++;
    }


    // Obtiene por índice (0-based). Lanza IndexOutOfBoundsException si es inválido.
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index: " + index);
        Node<T> cur;
        if (index <= size / 2) {
            cur = head;
            for (int i = 0; i < index; i++) cur = cur.getNext();
        } else {
            cur = tail;
            for (int i = size - 1; i > index; i--) cur = cur.getPrev();
        }
        return cur.getData();
    }
    
    // Elimina la primera ocurrencia. Devuelve true si se eliminó.
    public boolean remove(T data) {
        Node<T> cur = head;
        while (cur != null) {
            if ((cur.getData() == null && data == null) || (cur.getData() != null && cur.getData().equals(data))) {
                unlink(cur);
                return true;
            }
            cur = cur.getNext();
        }
        return false;
    }
    
    // Comprueba si existe el elemento
    public boolean contains(T data) {
        Node<T> cur = head;
        while (cur != null) {
            if ((cur.getData() == null && data == null) || (cur.getData() != null && cur.getData().equals(data))) return true;
            cur = cur.getNext();
        }
        return false;
    }
    
    // Indica si está vacía
    public boolean isEmpty() {
        return size == 0;
    }
    
    // Limpia la lista
    public void clear() {
        Node<T> cur = head;
        while (cur != null) {
            Node<T> next = cur.getNext();
            cur.setPrev(null);
            cur.setNext(null);
            cur.setData(null);
            cur = next;
        }
        head = tail = null;
        size = 0;
    }
    
    // Helper privado para desacoplar un nodo
    private void unlink(Node<T> node) {
        Node<T> prev = node.getPrev();
        Node<T> next = node.getNext();
        if (prev == null) {
            head = next;
        } else {
            prev.setNext(next);
            node.setPrev(null);
        }
        if (next == null) {
            tail = prev;
        } else {
            next.setPrev(prev);
            node.setNext(null);
        }
        node.setData(null); // ayuda al GC
        size--;
        if (size == 0) {
            head = tail = null;
        }
    }
}