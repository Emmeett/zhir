package library;

import library.items.LibraryItem;
import library.persons.Reader;
import java.util.*;

public class LibraryManagementSystem {
    private List<LibraryItem> items = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();
    private Map<LibraryItem, Integer> availableCopies = new HashMap<>();

    public void addBook(LibraryItem item, int copies) {
        items.add(item);
        availableCopies.put(item, copies);
    }
    public void removeBook(LibraryItem item) {
        items.remove(item);
        availableCopies.remove(item);
    }
    public void addReader(Reader reader) { readers.add(reader); }
    public void removeReader(Reader reader) { readers.remove(reader); }

    public boolean borrowItem(Reader reader, LibraryItem item) {
        int copies = availableCopies.getOrDefault(item, 0);
        if (copies <= 0) {
            throw new IllegalStateException("Нет доступных экземпляров: " + item.getTitle());
        }
        reader.borrowItem(item);
        availableCopies.put(item, copies - 1);
        item.setAvailable(copies - 1 > 0);
        System.out.println("Книга выдана: " + item.getTitle());
        return true;
    }

    public void returnItem(Reader reader, LibraryItem item, int daysBorrowed) {
        if (!reader.getBorrowedItems().contains(item)) {
            System.out.println("Эта книга не числится за читателем " + reader.getSurname());
            return;
        }
        int fine = reader.returnItem(item, daysBorrowed);
        availableCopies.put(item, availableCopies.getOrDefault(item, 0) + 1);
        item.setAvailable(true);
        if (fine > 0) {
            System.out.println("Книга возвращена. Штраф: " + fine + " руб.");
        } else {
            System.out.println("Книга возвращена вовремя.");
        }
    }

    public List<LibraryItem> searchItems(String query) {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.matches(query)) result.add(item);
        }
        return result;
    }

    public List<Reader> searchReaders(String query) {
        List<Reader> result = new ArrayList<>();
        for (Reader reader : readers) {
            if (reader.matches(query)) result.add(reader);
        }
        return result;
    }

    public int getAvailableCopies(LibraryItem item) {
        return availableCopies.getOrDefault(item, 0);
    }

    public List<LibraryItem> getItems() { return items; }
    public List<Reader> getReaders() { return readers; }
}
