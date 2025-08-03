
import com.sun.source.doctree.ReturnTree;
import java.util.HashMap;


class book {
    private String id;
    private String title;
    private String author;
    private boolean isBorrowed;

    public book(String id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getId() {return id;}
    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public boolean isBorrowed() {return isBorrowed;}

    public void borrow() {isBorrowed = true;}
    public void returnBook() {isBorrowed = false;}

    @Override
    public String toString(){
        return String.format("ID: %s | Title: %s | Author: %s | %s", id, title, author, isBorrowed ? "Borrowed" : "Available");

    }
}

class Library{
    private Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getID(), book);
    }

    public void addBook(Book book){
        books.put(books.getId(), book);
    }

    public void removeBook(String id){
        books.remove(id);
    }

    public Book findBook(String id){
        return new ArrayList<>(books.values());
    }

    public boolean borrowBook(String id){
        Bok book = book.get(id);
        if (book != null && !book.isBorrowed()){
            book.borrow();
            return true;
        }
        return false;
    }

    public boolean returnBook(String id){
        Book book = books.get(id);
        if(book != null && book.isBorrowed()){
            book.returnBook();
            return true;
        }
        return false;
    }
}

public class Main2 {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        while(true){
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. List book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.println("Choose an Option: ");
            String choice = scanner.nextLine();

            switch (choice){
                case "1":
                    addBookUI();
                    break;
                case "2":
                    removeBookUI();
                    break;
                case "3":
                    listBookUI();
                    break;
                case "4":
                    borrowBookUI();
                    break;
                case "5":
                    returnBookUI();
                    break;
                case "6":
                    System.out.println("Exiting....");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addBookUI(){
        
    }
}