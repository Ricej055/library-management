public LibraryApp() {
    this.library = new Library(Path.of("."));
}

public static void main(String[] args) {
    LibraryApp app = new LibraryApp();
    app.run();
}

private void run() {
    while (true) {
        System.out.println("\n=== Library Manager ===");
        System.out.println("1) Books  2) Authors  3) Members  4) Borrow  5) Return  6) Search  7) Save  0) Exit");
        System.out.print("> ");
        String choice = in.nextLine().trim();
        try {
            switch (choice) {
                case "1" -> booksMenu();
                case "2" -> authorsMenu();
                case "3" -> membersMenu();
                case "4" -> borrow();
                case "5" -> returns();
                case "6" -> search();
                case "7" -> { library.save(); System.out.println("Saved."); }
                case "0" -> { library.save(); System.out.println("Goodbye!"); return; }
                default -> System.out.println("Unknown option.");
            }
        } catch (Exception e) {
            System.out.println("[error] " + e.getMessage());
        }
    }
}

private void booksMenu() {
    while (true) {
        System.out.println("\n[Books]");
        listBooks();
        System.out.println("a) Add  d) Delete  b) Back");
        System.out.print("> ");
        String c = in.nextLine().trim();
        if (c.equalsIgnoreCase("b")) return;
        switch (c) {
            case "a" -> addBook();
            case "d" -> deleteBook();
            default -> System.out.println("Unknown");
        }
    }
}

private void authorsMenu() {
    while (true) {
        System.out.println("\n[Authors]");
        listAuthors();
        System.out.println("a) Add  d) Delete  b) Back");
        System.out.print("> ");
        String c = in.nextLine().trim();
        if (c.equalsIgnoreCase("b")) return;
        switch (c) {
            case "a" -> addAuthor();
            case "d" -> deleteAuthor();
            default -> System.out.println("Unknown");
        }
    }
}

private void membersMenu() {
    while (true) {
        System.out.println("\n[Members]");
        listMembers();
        System.out.println("a) Add  d) Delete  b) Back");
        System.out.print("> ");
        String c = in.nextLine().trim();
        if (c.equalsIgnoreCase("b")) return;
        switch (c) {
            case "a" -> addMember();
            case "d" -> deleteMember();
            default -> System.out.println("Unknown");
        }
    }
}

private void borrow() {
    listBooks();
    System.out.print("Book ID to borrow: ");
    int bookId = readInt();
    listMembers();
    System.out.print("Member ID: ");
    int memberId = readInt();
    library.borrowBook(bookId, memberId);
    System.out.println("Borrowed.");
}

private void returns() {
    listBooks();
    System.out.print("Book ID to return: ");
    int bookId = readInt();
    System.out.print("Member ID (who borrowed): ");
    int memberId = readInt();
    library.returnBook(bookId, memberId);
    System.out.println("Returned.");
}

private void search() {
    System.out.println("Search by: 1) Title  2) Author name");
    System.out.print("> ");
    String c = in.nextLine().trim();
    System.out.print("Query: ");
    String q = in.nextLine().trim();
    switch (c) {
        case "1" -> {
            List<Book> books = library.findBooksByTitle(q);
            if (books.isEmpty()) System.out.println("No books found.");
            books.forEach(this::printBook);
        }
        case "2" -> {
            List<Author> authors = library.findAuthorByName(q);
            if (authors.isEmpty()) System.out.println("No authors found.");
            authors.forEach(a -> System.out.println(a));
        }
        default -> System.out.println("Unknown");
    }
}

private void addBook() {
    System.out.print("Title: ");
    String title = in.nextLine();
    listAuthors();
    System.out.print("Author ID: ");
    int authorId = readInt();
    System.out.print("Year: ");
    int year = readInt();
    System.out.print("ISBN: ");
    String isbn = in.nextLine();
    library.addBook(title, authorId, year, isbn);
    System.out.println("Added.");
}

private void deleteBook() {
    System.out.print("Book ID to delete: ");
    int id = readInt();
    boolean ok = library.removeBook(id);
    System.out.println(ok ? "Deleted." : "Cannot delete (not found or borrowed).");
}

private void addAuthor() {
    System.out.print("Author name: ");
    String name = in.nextLine();
    library.addAuthor(name);
    System.out.println("Added.");
}

private void deleteAuthor() {
    System.out.print("Author ID to delete: ");
    int id = readInt();
    boolean ok = library.removeAuthor(id);
    System.out.println(ok ? "Deleted." : "Cannot delete (in use or not found).");
}

private void addMember() {
    System.out.print("Member name: ");
    String name = in.nextLine();
    System.out.print("Email: ");
    String email = in.nextLine();
    library.addMember(name, email);
    System.out.println("Added.");
}

private void deleteMember() {
    System.out.print("Member ID to delete: ");
    int id = readInt();
    boolean ok = library.removeMember(id);
    System.out.println(ok ? "Deleted." : "Cannot delete (has borrowed books or not found).");
}

private void listBooks() { library.getAllBooks().forEach(this::printBook); }
private void listAuthors() { library.getAllAuthors().forEach(System.out::println); }
private void listMembers() { library.getAllMembers().forEach(System.out::println); }

private void printBook(Book b) {
    Optional<Author> a = library.getAuthor(b.getAuthorId());
    String by = a.map(Author::getName).orElse("?");
    String status = b.isBorrowed() ? ("[borrowed by " + b.getBorrowedByMemberId() + "]") : "[available]";
    System.out.printf("%d: %s (%d) by %s %s%n", b.getId(), b.getTitle(), b.getYear(), by, status);
}

private int readInt() {
    while (true) {
        String s = in.nextLine().trim();
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { System.out.print("Enter a number: "); }
    }
}
