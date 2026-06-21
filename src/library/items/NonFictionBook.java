package library.items;

public class NonFictionBook extends Book {
    protected String subjectArea;

    public NonFictionBook(String title,int year, String author, String isbn, String subjectArea) {
        super(title,year,author,isbn);
        this.subjectArea=subjectArea;
    }

    public void setSubjectArea(String subjectArea) {
        this.subjectArea = subjectArea;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getSubjectArea() {
        return subjectArea;
    }
    @Override
    public String getBookDetails() {
        return "Науч. книга: " + title + ", автор: " + author + ", область: " + subjectArea;
    }

    @Override
    public boolean matches(String query) {
        return super.matches(query) || subjectArea.toLowerCase().contains(query.toLowerCase())
                || query.equalsIgnoreCase(String.valueOf(isAvailable()));
    }

    public String toString(){
        return getBookDetails();
    }
}