package entity;

public class BorrowedItem {
    private Integer id;
    private String name;
    private String status;
    private Integer idBorrowed;
    private Integer idBook;
    private Integer quantity;

    public BorrowedItem() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getIdBorrowed() { return idBorrowed; }
    public void setIdBorrowed(Integer idBorrowed) { this.idBorrowed = idBorrowed; }
    public Integer getIdBook() { return idBook; }
    public void setIdBook(Integer idBook) { this.idBook = idBook; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}