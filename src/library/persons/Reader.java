package library.persons;

import library.interfaces.Searchable;
import library.items.LibraryItem;
import java.util.*;

public abstract class Reader implements Searchable<Reader> {
    protected String name;
    protected String surname;
    protected String readerTicket;
    protected List<LibraryItem> borrowedItems = new ArrayList<>();
    private static final int LOAN_DAYS = 14;
    private static final int FINE_PER_DAY = 10;

    public Reader(String name,String surname,String readerTicket) {
        this.name=name;
        this.surname=surname;
        this.readerTicket=readerTicket;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setReaderTicket(String readerTicket) {
        this.readerTicket = readerTicket;
    }

    public String getName() {return name;}
    public String getSurname() {return surname;}
    public String getReaderTicket() {return readerTicket;}
    public List<LibraryItem> getBorrowedItems() {return borrowedItems;}

    public void borrowItem(LibraryItem item) {
        item.borrowItem(this);
        borrowedItems.add(item);
    }
    public int returnItem(LibraryItem item, int daysBorrowed) {
        borrowedItems.remove(item);
        item.returnItem();
        return daysBorrowed > LOAN_DAYS ? (daysBorrowed - LOAN_DAYS) * FINE_PER_DAY : 0;
    }

    @Override
    public boolean matches(String query) {
        return readerTicket.toLowerCase().equals(query) || surname.toLowerCase().contains(query.toLowerCase());
    }

    public String toString(){
        return "Имя: " + name + " " +  surname + ", номер билета: " +  readerTicket;
    }
}
