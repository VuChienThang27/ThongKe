package dto;

public class BookStatisticResult {
    private int bookId;
    private String barcode;
    private String title;
    private String author;
    private int totalBorrows;

    public BookStatisticResult() {}

    public BookStatisticResult(int bookId, String barcode, String title, String author, int totalBorrows) {
        this.bookId = bookId;
        this.barcode = barcode;
        this.title = title;
        this.author = author;
        this.totalBorrows = totalBorrows;
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getTotalBorrows() { return totalBorrows; }
    public void setTotalBorrows(int totalBorrows) { this.totalBorrows = totalBorrows; }
}