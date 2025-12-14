public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // Add books
        Book b1 = new Book("Alex", "Science World", 300);
        Book b2 = new Ebook("Ibrahim", "History Times", 200, 5.0);

        lib.addBook(b1);
        lib.addBook(b2);

        // Show all books
        System.out.println("All books in library:");
        lib.showBooks();

        // Search
        System.out.println("\nSearching for 'History Times'");
        Book found = lib.search("History Times");
        if (found != null) {
            System.out.println("Book found:");
            found.summary();
        } else {
            System.out.println("Book not found.");
        }

        // Remove
        lib.removeBook(b1);
        System.out.println("\nAfter removing Science World:");
        lib.showBooks();
    }
}
