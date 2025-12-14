public class Book implements Readable {
    private String author;
    private String title;
    private int pages;

    public Book(String author, String title, int pages) {
        this.author = author;
        this.title = title;
        this.pages = pages;
    }

    public void read() {
        System.out.println("Reading the book: " + title + " by " + author);
    }
    public void summary(){
        System.out.println("Pages:"+pages);
        System.out.println("Title:"+title);
        System.out.println("Author:"+author);
        System.out.println("Description:This is the book of history in which author discusses about moen-jo-daro");
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public void setPages(int pages) {
        this.pages = pages;
    }
    public int getPages() {
        return pages;
    }
}
