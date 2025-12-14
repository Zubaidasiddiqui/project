public class Ebook extends Book {
    private double fileSize;
    
    public Ebook(String author, String title, int pages, double fileSize) {
        super(author, title, pages);
        this.fileSize=fileSize;
    }
    public void setFileSize(double fileSize){
        this.fileSize=fileSize;
    }
    public double getFileSize(){
        return fileSize;
    }
    @Override
    public void read(){
        System.out.println("Reading the ebook with file size:"+fileSize+" MB");
    }

}
