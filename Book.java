public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private int pages;

    // Default constructor
    public Book() {
        this.id = "";
        this.title = "";
        this.author = "";
        this.isbn = "";
        this.pages = 0;
    }

    // Parameterized constructor
    public Book(String id, String title, String author, String isbn, int pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPages() { return pages; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setPages(int pages) { this.pages = pages; }

    // Print book info
    public void printBookInfo() {
        System.out.printf("ID: %s | Title: %s | Author: %s | ISBN: %s | Pages: %d%n",
                id, title, author, isbn, pages);
    }
}
