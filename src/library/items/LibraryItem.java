package library.items;

import library.interfaces.Searchable;
import library.persons.Reader;
import java.util.*;

public abstract class LibraryItem implements Searchable<LibraryItem> {
    protected String title;
    protected int year;
    protected boolean available;
    protected List<Reader> borrowers = new ArrayList<>();

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
        this.available = true;
    }

    public void setTitle(String title) { this.title = title; }
    public void setYear(int year) { this.year = year; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public List<Reader> getBorrowers() { return borrowers; }

    public void borrowItem(Reader reader) { borrowers.add(reader); }
    public void returnItem() {}

    public boolean matches(String query) {
        return title.toLowerCase().contains(query.toLowerCase());
    }

    public String toString() { return title + " (" + year + ")"; }
}