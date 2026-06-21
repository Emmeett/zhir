package main;

import library.LibraryManagementSystem;
import library.items.Book;
import library.items.FictionBook;
import library.items.LibraryItem;
import library.items.NonFictionBook;
import library.persons.Professor;
import library.persons.Reader;
import library.persons.Student;

import java.util.*;

public class Main {
    private static final Scanner scan = new Scanner(System.in);
    private static final LibraryManagementSystem system = new LibraryManagementSystem();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\nМеню библиотеки:");
            System.out.println("1.  Добавить книгу");
            System.out.println("2.  Добавить читателя");
            System.out.println("3.  Выдать книгу");
            System.out.println("4.  Вернуть книгу");
            System.out.println("5.  Поиск книги");
            System.out.println("6.  Поиск читателя");
            System.out.println("7.  Показать все книги");
            System.out.println("8.  Показать всех читателей");
            System.out.println("9.  Удалить книгу");
            System.out.println("10. Удалить читателя");
            System.out.println("11. Изменить книгу");
            System.out.println("12. Изменить читателя");
            System.out.println("0.  Выход");
            System.out.print("Ваш выбор: ");
            String choice = scan.nextLine().trim();

            try {
                switch (choice) {
                    case "1":  addBook();    break;
                    case "2":  addReader();  break;
                    case "3":  borrow();     break;
                    case "4":  returnBook(); break;
                    case "5":  searchBook(); break;
                    case "6":  searchReader(); break;
                    case "7":  system.getItems().forEach(System.out::println);   break;
                    case "8":  system.getReaders().forEach(System.out::println); break;
                    case "9":  deleteBook();   break;
                    case "10": deleteReader(); break;
                    case "11": updateBook();   break;
                    case "12": updateReader(); break;
                    case "0":  running = false; break;
                    default:   System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        scan.close();
    }

    private static void addBook() {
        System.out.print("Тип книги (1 - худож. | 2 - науч.): ");
        String type = scan.nextLine().trim();
        if (!type.equals("1") && !type.equals("2")) {
            System.out.println("Некорректное значение");
            return;
        }
        System.out.print("Название: ");
        String title = scan.nextLine().trim();
        System.out.print("Автор: ");
        String author = scan.nextLine().trim();
        System.out.print("Год издания: ");
        int year = Integer.parseInt(scan.nextLine().trim());
        System.out.print("ISBN: ");
        String isbn = scan.nextLine().trim();
        System.out.print("Кол-во экземпляров: ");
        int copies = Integer.parseInt(scan.nextLine().trim());

        LibraryItem book;
        if (type.equals("1")) {
            System.out.print("Жанр: ");
            book = new FictionBook(title, year, author, isbn, scan.nextLine().trim());
        } else {
            System.out.print("Тематика: ");
            book = new NonFictionBook(title, year, author, isbn, scan.nextLine().trim());
        }
        system.addBook(book, copies);
        System.out.println("Книга добавлена.");
    }

    private static void addReader() {
        System.out.print("Тип (1 - студент | 2 - преподаватель): ");
        String type = scan.nextLine().trim();
        if (!type.equals("1") && !type.equals("2")) {
            System.out.println("Некорректное значение");
            return;
        }
        System.out.print("Имя: ");
        String name = scan.nextLine().trim();
        System.out.print("Фамилия: ");
        String surname = scan.nextLine().trim();
        System.out.print("Номер читательского билета: ");
        String readerTicket = scan.nextLine().trim();

        Reader reader;
        if (type.equals("1")) {
            System.out.print("Номер студенческого билета: ");
            reader = new Student(name, surname, readerTicket, scan.nextLine().trim());
        } else {
            System.out.print("Кафедра/подразделение: ");
            reader = new Professor(name, surname, readerTicket, scan.nextLine().trim());
        }
        system.addReader(reader);
        System.out.println("Читатель добавлен.");
    }

    private static LibraryItem findBook() {
        System.out.print("ISBN книги: ");
        String isbn = scan.nextLine().trim();
        List<LibraryItem> found = system.searchItems(isbn);
        return found.isEmpty() ? null : found.get(0);
    }

    private static Reader findReader() {
        System.out.print("Номер читательского билета: ");
        String ticket = scan.nextLine().trim();
        List<Reader> found = system.searchReaders(ticket);
        return found.isEmpty() ? null : found.get(0);
    }

    private static void borrow() {
        LibraryItem item = findBook();
        Reader reader = findReader();
        if (item != null && reader != null) {
            system.borrowItem(reader, item);
        } else {
            System.out.println("Книга или читатель не найдены.");
        }
    }

    private static void returnBook() {
        LibraryItem item = findBook();
        Reader reader = findReader();
        if (item != null && reader != null) {
            System.out.print("Сколько дней книга была на руках: ");
            int days = Integer.parseInt(scan.nextLine().trim());
            system.returnItem(reader, item, days);
        } else {
            System.out.println("Книга или читатель не найдены.");
        }
    }

    private static void searchBook() {
        System.out.print("Запрос (название / автор / ISBN / жанр / тематика): ");
        String query = scan.nextLine().trim();
        List<LibraryItem> result = system.searchItems(query);
        if (result.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            result.forEach(System.out::println);
        }
    }

    private static void searchReader() {
        System.out.print("Запрос (фамилия / номер билета / подразделение): ");
        String query = scan.nextLine().trim();
        List<Reader> result = system.searchReaders(query);
        if (result.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            result.forEach(System.out::println);
        }
    }

    private static void deleteBook() {
        LibraryItem item = findBook();
        if (item == null) {
            System.out.println("Книга не найдена.");
        } else {
            system.removeBook(item);
            System.out.println("Книга \"" + item.getTitle() + "\" удалена.");
        }
    }

    private static void deleteReader() {
        Reader reader = findReader();
        if (reader == null) {
            System.out.println("Читатель не найден.");
        } else {
            system.removeReader(reader);
            System.out.println("Читатель " + reader.getName() + " " + reader.getSurname() + " удалён.");
        }
    }

    private static void updateBook() {
        LibraryItem item = findBook();
        if (item == null) {
            System.out.println("Книга не найдена.");
            return;
        }
        if (!(item instanceof Book)) {
            System.out.println("Элемент не является книгой.");
            return;
        }
        Book book = (Book) item;
        System.out.println("Текущие данные: " + book.getBookDetails());
        System.out.println("Что изменить?");
        System.out.println("1. Название");
        System.out.println("2. Автора");
        System.out.println("3. Год выпуска");
        if (book instanceof FictionBook)    System.out.println("4. Жанр");
        if (book instanceof NonFictionBook) System.out.println("4. Тематику");
        System.out.print("Ваш выбор: ");
        switch (scan.nextLine().trim()) {
            case "1":
                System.out.print("Новое название: ");
                book.setTitle(scan.nextLine().trim());
                break;
            case "2":
                System.out.print("Новый автор: ");
                book.setAuthor(scan.nextLine().trim());
                break;
            case "3":
                System.out.print("Новый год: ");
                book.setYear(Integer.parseInt(scan.nextLine().trim()));
                break;
            case "4":
                if (book instanceof FictionBook) {
                    System.out.print("Новый жанр: ");
                    ((FictionBook) book).setGenre(scan.nextLine().trim());
                } else if (book instanceof NonFictionBook) {
                    System.out.print("Новая тематика: ");
                    ((NonFictionBook) book).setSubjectArea(scan.nextLine().trim());
                }
                break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }
        System.out.println("Изменения сохранены.");
    }

    private static void updateReader() {
        Reader reader = findReader();
        if (reader == null) {
            System.out.println("Читатель не найден.");
            return;
        }
        System.out.println("Текущие данные: " + reader);
        System.out.println("Что изменить?");
        System.out.println("1. Имя");
        System.out.println("2. Фамилию");
        System.out.println("3. Номер билета");
        if (reader instanceof Student)   System.out.println("4. Номер студенческого билета");
        if (reader instanceof Professor) System.out.println("4. Кафедру");
        System.out.print("Ваш выбор: ");
        switch (scan.nextLine().trim()) {
            case "1":
                System.out.print("Новое имя: ");
                reader.setName(scan.nextLine().trim());
                break;
            case "2":
                System.out.print("Новая фамилия: ");
                reader.setSurname(scan.nextLine().trim());
                break;
            case "3":
                System.out.print("Новый номер билета: ");
                reader.setReaderTicket(scan.nextLine().trim());
                break;
            case "4":
                if (reader instanceof Student) {
                    System.out.print("Новый номер студента: ");
                    ((Student) reader).setStudentId(scan.nextLine().trim());
                } else if (reader instanceof Professor) {
                    System.out.print("Новая кафедра: ");
                    ((Professor) reader).setDepartment(scan.nextLine().trim());
                }
                break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }
        System.out.println("Изменения сохранены: " + reader);
    }
}
