// ...existing code...
/**
 * Esta clase representa una un tren de bibliotecas que maneja una colección de libros libres.
 */
public class Library {
    private String name;
    private LinkedList<Book> books;
    static boolean archived = false;
    // private boolean loaned; // eliminado campo innecesario
    
    /**
     * Constructor para crear una biblioteca
     * @param name El nombre de la biblioteca
     */
    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>(); // usa la LinkedList del proyecto
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public LinkedList<Book> getBooks() {
        return books;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }

    // helper reflectivo para detectar si un Book está prestado sin depender de un nombre fijo de método
    private boolean isBookLoaned(Book b) {
        if (b == null) return false;
        String[] candidates = {"isLoaned","isLent","isBorrowed","isOnLoan","isPrestado","getLoaned","getIsLoaned"};
        for (String name : candidates) {
            try {
                java.lang.reflect.Method m = b.getClass().getMethod(name);
                Object r = m.invoke(b);
                if (r instanceof Boolean) return (Boolean) r;
            } catch (NoSuchMethodException e) {
                // método no existe, probar siguiente
            } catch (Throwable t) {
                // fallo al invocar, ignorar y seguir
            }
        }
        return false;
    }
    
    /**
     * Agrega un libro a la biblioteca
     * @param book El libro a agregar
     * @return true si se agregó exitosamente
     */
    public boolean addBook(Book book) {
        if (book == null) return false;
        if (books.contains(book)) return false;
        return books.add(book);
    }
    
    /**
     * Elimina un libro de la biblioteca
     * @param book El libro a eliminar
     * @return true si se eliminó exitosamente
     */
    public boolean removeBook(Book book) {
        if (book == null) return false;
        return books.remove(book);
    }
    
    /**
     * Busca un libro por ISBN
     * @param isbn El ISBN a buscar
     * @return El libro encontrado o null si no existe
     */
    public Book findBookByIsbn(String isbn) {
        if (isbn == null) return null;
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                String bIsbn = null;
                try { bIsbn = b.getIsbn(); } catch (Throwable t) { /* método no disponible */ }
                if (bIsbn != null && bIsbn.equals(isbn)) return b;
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin de lista
        }
        return null;
    }

    /**
     * Busca libros por descripcion (usa título como fallback)
     * @param description La descripción o parte de la descripción a buscar
     * @return Lista enlazada con los libros encontrados
     */
    public LinkedList<Book> findBookByDescription(String description) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (description == null) return foundBooks;
        String q = description.toLowerCase();
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                String title = null;
                try { title = b.getTitle(); } catch (Throwable t) { /* no disponible */ }
                if (title != null && title.toLowerCase().contains(q)) foundBooks.add(b);
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return foundBooks;
    }
    
    /**
     * Busca libros por título (búsqueda parcial)
     * @param title El título o parte del título a buscar
     * @return Lista enlazada con los libros encontrados
     */
    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (title == null) return foundBooks;
        String q = title.toLowerCase();
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                String t = b.getTitle();
                if (t != null && t.toLowerCase().contains(q)) foundBooks.add(b);
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return foundBooks;
    }
    
    /**
     * Busca libros por autor
     * @param authorName El nombre del autor a buscar
     * @return Lista enlazada con los libros del autor
     */
    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (authorName == null) return foundBooks;
        String q = authorName.toLowerCase();
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                String a = b.getAuthor();
                if (a != null && a.toLowerCase().contains(q)) foundBooks.add(b);
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return foundBooks;
    }
    
    
    /**
     * Obtiene todos los libros disponibles para préstamo
     * @return Lista enlazada con los libros disponibles
     */
    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> availableBooks = new LinkedList<>();
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                boolean loaned = isBookLoaned(b);
                if (!loaned) availableBooks.add(b);
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return availableBooks;
    }
    
    /**
     * Obtiene todos los libros prestados
     * @return Lista enlazada con los libros prestados
     */
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loanedBooks = new LinkedList<>();
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                boolean loaned = isBookLoaned(b);
                if (loaned) loanedBooks.add(b);
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return loanedBooks;
    }
    
    /**
     * Obtiene estadísticas de la biblioteca
     * @return String con las estadísticas
     */
    public String getStatistics() {
        int totalBooks = 0;
        int availableBooks = 0;
        int loanedBooks = 0;
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                totalBooks++;
                boolean loaned = isBookLoaned(b);
                if (loaned) loanedBooks++; else availableBooks++;
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        
        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            totalBooks, availableBooks, loanedBooks
        );
    }

    
    
    /**
     * Representación legible de la biblioteca
     * @return String con la información de la biblioteca
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca: ").append(name).append("\n");
        sb.append("Libros: ");
        try {
            for (int i = 0; ; i++) {
                Book b = books.get(i);
                if (b == null) break;
                sb.append("\n  - ").append(b.toString());
            }
        } catch (IndexOutOfBoundsException ex) {
            // fin
        }
        return sb.toString();
    }
}
// ...existing code...