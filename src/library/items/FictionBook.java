package library.items;

public class FictionBook extends Book {
    protected String genre;

    public FictionBook(String title,int year, String author, String isbn, String genre) {
        super(title,year,author,isbn);
        this.genre=genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
    public String getGenre() {
        return genre;
    }
    @Override
    public String getBookDetails() {
        return "Худож. книга: " + title + ", автор: " + author + ", жанр: " + genre;
    }

    @Override
    public boolean matches(String query) {
        return super.matches(query) || genre.toLowerCase().contains(query.toLowerCase())
                || query.equalsIgnoreCase(String.valueOf(isAvailable()));
    }

    public String toString(){
        return getBookDetails();
    }
}
