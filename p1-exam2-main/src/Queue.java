/**
 * Implementación de una estructura de datos de tipo Cola (Queue) basada en la
 * clase LinkedList del proyecto. Funciona bajo el principio FIFO (First-In, First-Out).
 * @param <T> El tipo de elementos que se almacenarán en la cola.
 */
public class Queue<T> {

    private LinkedList<T> list;

    /**
     * Constructor que inicializa una cola vacía.
     */
    public Queue() {
        this.list = new LinkedList<>();
    }

    /**
     * Añade un elemento al final de la cola.
     * @param item El elemento a añadir.
     */
    public void enqueue(T item) {
        list.add(item);
    }

    /**
     * Elimina y devuelve el elemento al frente de la cola.
     * @return El elemento que estaba al frente de la cola, o null si la cola está vacía.
     */
    public T dequeue() {
        if (isEmpty()) {
            return null; // O lanzar NoSuchElementException
        }
        // Obtener el primer elemento
        T firstItem = list.get(0);
        // Eliminarlo de la lista
        list.remove(firstItem);
        return firstItem;
    }

    /**
     * Devuelve el elemento al frente de la cola sin eliminarlo.
     * @return El elemento que está al frente, o null si la cola está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /**
     * Comprueba si la cola está vacía.
     * @return true si la cola no contiene elementos.
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Devuelve una representación en String de la cola.
     * @return Un String que muestra los elementos de la cola desde el frente hacia el final.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Queue (frente -> final): [");
        try {
            for (int i = 0; ; i++) {
                sb.append(list.get(i));
                // Intenta ver si hay un próximo elemento para añadir una coma
                list.get(i + 1);
                sb.append(", ");
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }
        sb.append("]");
        return sb.toString();
    }
}