public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===");
        System.out.println("Aplicación Java de consola iniciada.\n");

        // Crear una biblioteca
        Library library = new Library("Biblioteca Central");

        // Crear Stack para historial de préstamos y Queue para lista de espera
        Stack<Book> loanHistory = new Stack<>();
        Queue<String> waitingListCienAnos = new Queue<>();
        System.out.println("⚙️  Inicializando historial de préstamos (Stack) y cola de espera (Queue).\n");

        // Crear algunos libros
        Book book1 = new Book("El Quijote", "978-84-376-0494-7", "Miguel de Cervantes", 1605);
        Book book2 = new Book("Cien años de soledad", "978-84-376-0495-4", "Gabriel García Márquez", 1967);
        Book book3 = new Book("1984", "978-84-376-0496-1", "George Orwell", 1949);
        Book book4 = new Book("El amor en los tiempos del cólera", "978-84-376-0497-8", "Gabriel García Márquez", 1985);

        // Agregar libros a la biblioteca
        System.out.println("📚 AGREGANDO LIBROS A LA BIBLIOTECA:");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        System.out.println("✅ Libros agregados exitosamente\n");

        // Mostrar información de la biblioteca
        System.out.println("📊 INFORMACIÓN DE LA BIBLIOTECA:");
        System.out.println(library);
        System.out.println(library.getStatistics());

        // Buscar libros por título
        System.out.println("\n🔍 BÚSQUEDA POR TÍTULO ('amor'):");
        LinkedList<Book> searchResults = library.findBooksByTitle("amor");
        try {
            for (int i = 0; ; i++) {
                System.out.println("  - " + searchResults.get(i));
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }

        // Buscar libros por autor
        System.out.println("\n🔍 BÚSQUEDA POR AUTOR ('García Márquez'):");
        LinkedList<Book> authorBooks = library.findBooksByAuthor("García Márquez");
        try {
            for (int i = 0; ; i++) {
                System.out.println("  - " + authorBooks.get(i));
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }

        // Prestar algunos libros
        System.out.println("\n📖 SIMULANDO PRÉSTAMOS:");
        Book foundBook = library.findBookByIsbn("978-84-376-0494-7");
        if (foundBook != null && foundBook.lend()) {
            System.out.println("✅ Se prestó: " + foundBook.getTitle());
            loanHistory.push(foundBook); // Uso de Stack: añadir al historial
        }

        foundBook = library.findBookByIsbn("978-84-376-0495-4");
        if (foundBook != null && foundBook.lend()) {
            System.out.println("✅ Se prestó: " + foundBook.getTitle());
            loanHistory.push(foundBook); // Uso de Stack: añadir al historial
        }

        // Intentar prestar un libro ya prestado y usar la Queue
        System.out.println("\n⏳ INTENTANDO PRESTAR UN LIBRO OCUPADO:");
        Book cienAnos = library.findBookByIsbn("978-84-376-0495-4");
        if (cienAnos != null && !cienAnos.isAvailable()) {
            System.out.println("❌ El libro '" + cienAnos.getTitle() + "' no está disponible.");
            String user1 = "Usuario A";
            waitingListCienAnos.enqueue(user1); // Uso de Queue: añadir a la lista de espera
            System.out.println("-> " + user1 + " ha sido añadido a la lista de espera.");
            String user2 = "Usuario B";
            waitingListCienAnos.enqueue(user2); // Uso de Queue: añadir a la lista de espera
            System.out.println("-> " + user2 + " ha sido añadido a la lista de espera.");
        }

        System.out.println("\n📋 " + waitingListCienAnos); // Mostrar estado de la cola

        // Mostrar libros disponibles y prestados
        System.out.println("\n📚 LIBROS DISPONIBLES:");
        LinkedList<Book> available = library.getAvailableBooks();
        try {
            for (int i = 0; ; i++) {
                System.out.println("  - " + available.get(i));
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }

        System.out.println("\n📤 LIBROS PRESTADOS:");
        LinkedList<Book> loaned = library.getLoanedBooks();
        try {
            for (int i = 0; ; i++) {
                System.out.println("  - " + loaned.get(i));
            }
        } catch (IndexOutOfBoundsException e) {
            // Se alcanzó el final de la lista
        }

        // Mostrar estadísticas finales
        System.out.println("\n📊 ESTADÍSTICAS FINALES:");
        System.out.println(library.getStatistics());

        // Mostrar historial de préstamos desde el Stack
        System.out.println("\n📜 HISTORIAL DE PRÉSTAMOS (LIFO):");
        System.out.println(loanHistory);

        // Devolver un libro y procesar la Queue
        System.out.println("\n🔄 DEVOLVIENDO LIBRO Y PROCESANDO LISTA DE ESPERA:");
        if (cienAnos != null) {
            cienAnos.returnBook();
            System.out.println("✅ El libro '" + cienAnos.getTitle() + "' ha sido devuelto.");
            if (!waitingListCienAnos.isEmpty()) {
                String nextUser = waitingListCienAnos.dequeue(); // Uso de Queue: atender al siguiente
                System.out.println("🔔 Notificando a '" + nextUser + "': el libro ya está disponible.");
            }
        }
        System.out.println("📋 " + waitingListCienAnos); // Mostrar estado de la cola después de procesar

        // Sacar un elemento del historial de préstamos
        Book lastLoaned = loanHistory.pop(); // Uso de Stack: sacar el último elemento
        System.out.println("\n🔙 Se procesó el último préstamo del historial: '" + lastLoaned.getTitle() + "'");
        System.out.println("📜 " + loanHistory);

        if (args.length > 0) {
            System.out.println("\n💻 ARGUMENTOS RECIBIDOS:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("  " + (i + 1) + ": " + args[i]);
            }
        }

        System.out.println("\n🎉 Demostración completada.");
    }
}