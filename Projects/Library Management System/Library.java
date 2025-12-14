import java.util.ArrayList;
public class Library {
    private ArrayList<Book>books;

    public Library(){
        this.books=new ArrayList<>();
    }
    public void addBook(Book b){
        books.add(b);
    }
    public void removeBook(Book b){
        books.remove(b);
    }
    public Book search(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public void showBooks() {
        for (Book b : books) {
            b.summary();
            System.out.println();
        }
    }
}
