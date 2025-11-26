/**
 * Implementación de una estructura de datos de tipo Pila (Stack) basada en la
 * clase LinkedList del proyecto. Funciona bajo el principio LIFO (Last-In, First-Out).
 * @param <T> El tipo de elementos que se almacenarán en la pila.
 */
public class Stack<T> {

    private LinkedList<T> list;

    /**
     * Constructor que inicializa una pila vacía.
     */
    public Stack() {
        this.list = new LinkedList<>();
    }

    /**
     * Añade un elemento a la cima de la pila.
     * @param item El elemento a añadir.
     */
    public void push(T item) {
        // Añadimos al principio de la lista para que sea la cima de la pila
        list.addFirst(item);
    }

    /**
     * Elimina y devuelve el elemento en la cima de la pila.
     * @return El elemento que estaba en la cima, o null si la pila está vacía.
     */
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        // El elemento en la cima es el primero de la lista
        T topItem = list.get(0);
        // Lo eliminamos
        list.remove(topItem);
        return topItem;
    }

    /**
     * Devuelve el elemento en la cima de la pila sin eliminarlo.
     * @return El elemento que está en la cima, o null si la pila está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /**
     * Comprueba si la pila está vacía.
     * @return true si la pila no contiene elementos.
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Devuelve una representación en String de la pila.
     * @return Un String que muestra los elementos de la pila desde la cima hacia el fondo.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stack (cima -> fondo): [");
        try {
            for (int i = 0; ; i++) {
                sb.append(list.get(i));
                list.get(i + 1); // Provoca la excepción si es el último
                sb.append(", ");
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }
        sb.append("]");
        return sb.toString();
    }
}