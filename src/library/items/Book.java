package library.items;

public abstract class Book extends LibraryItem {
    protected String author;
    protected String isbn;

    public Book(String title, int year, String author, String isbn) {
        super(title, year);
        this.author = author;
        this.isbn = isbn;
    }

    public void setAuthor(String author) { this.author = author; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    public abstract String getBookDetails();

    @Override
    public boolean matches(String query) {
        return super.matches(query)
                || author.toLowerCase().contains(query.toLowerCase())
                || isbn.toLowerCase().contains(query.toLowerCase());
    }
}