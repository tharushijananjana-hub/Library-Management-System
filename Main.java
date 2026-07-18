import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// 1. Book Class
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "Book ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Status: " + (isAvailable ? "Available" : "Borrowed");
    }
}

// 2. Member Class (Using Linked List node concept implicitly or standalone)
class Member {
    private String memberId;
    private String name;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Member ID: " + memberId + " | Name: " + name;
    }
}

// 3. Custom Queue for Waiting List
class WaitingQueue {
    private Queue<String> queue;

    public WaitingQueue() {
        this.queue = new LinkedList<>(); // Using Java's Queue implementation
    }

    public void addToWaitingList(String memberName) {
        queue.add(memberName);
        System.out.println(memberName + " added to the waiting list.");
    }

    public String serveNextMember() {
        return queue.poll();
    }

    public void viewWaitingList() {
        if (queue.isEmpty()) {
            System.out.println("Waiting list is empty.");
            return;
        }
        System.out.println("--- Current Waiting List ---");
        int pos = 1;
        for (String member : queue) {
            System.out.println(pos + ". " + member);
            pos++;
        }
    }
    
    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// 4. Library Class (Handles main logic and Data Structures)
class Library {
    // Data Structure 1: ArrayList (Dynamic Array) for Books
    private ArrayList<Book> books;
    // Data Structure 2: LinkedList for Members
    private LinkedList<Member> members;
    // Data Structure 3: Queue for Waiting List
    private WaitingQueue waitingQueue;

    public Library() {
        books = new ArrayList<>();
        members = new LinkedList<>();
        waitingQueue = new WaitingQueue();
    }

    // --- Book Management ---
    public void addBook(String id, String title, String author) {
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void deleteBook(String id) {
        Book toRemove = null;
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(id)) {
                toRemove = book;
                break;
            }
        }
        if (toRemove != null) {
            books.remove(toRemove);
            System.out.println("Book deleted successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void searchBook(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found with the given title.");
        }
    }

    // Algorithm: Bubble Sort to sort books alphabetically by title
    public void bubbleSortBooks() {
        int n = books.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (books.get(j).getTitle().compareToIgnoreCase(books.get(j + 1).getTitle()) > 0) {
                    // Swap elements
                    Book temp = books.get(j);
                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);
                }
            }
        }
        System.out.println("Books sorted successfully by Title using Bubble Sort!");
    }

    // --- Member Management ---
    public void addMember(String id, String name) {
        members.add(new Member(id, name));
        System.out.println("Member registered successfully!");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No registered members.");
            return;
        }
        System.out.println("\n--- Library Members ---");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void deleteMember(String id) {
        Member toRemove = null;
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(id)) {
                toRemove = member;
                break;
            }
        }
        if (toRemove != null) {
            members.remove(toRemove);
            System.out.println("Member removed successfully!");
        } else {
            System.out.println("Member not found.");
        }
    }

    // --- Borrow & Return Logic ---
    public void borrowBook(String bookId, String memberName) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println(memberName + " successfully borrowed '" + book.getTitle() + "'.");
                } else {
                    System.out.println("Book is currently unavailable.");
                    System.out.print("Would you like to join the waiting list for this book? (yes/no): ");
                    Scanner sc = new Scanner(System.in);
                    String choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("yes")) {
                        waitingQueue.addToWaitingList(memberName);
                    }
                }
                return;
            }
        }
        System.out.println("Book ID not found.");
    }

    public void returnBook(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(bookId)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book '" + book.getTitle() + "' returned successfully!");
                    
                    // Check if someone is in the waiting list
                    if (!waitingQueue.isEmpty()) {
                        String nextMember = waitingQueue.serveNextMember();
                        book.setAvailable(false);
                        System.out.println("Notification: Book immediately assigned to the next member in waiting list: " + nextMember);
                    }
                } else {
                    System.out.println("This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book ID not found.");
    }

    public void viewWaitingList() {
        waitingQueue.viewWaitingList();
    }
}

// 5. Main Class (Final Menu UI)
public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Adding some sample data for quick testing
        library.addBook("B001", "Java Programming", "James Gosling");
        library.addBook("B002", "Data Structures", "Robert Lafore");
        library.addBook("B003", "Algorithms", "Thomas Cormen");
        library.addMember("M001", "Amal Perera");
        library.addMember("M002", "Nimal Silva");

        do {
            System.out.println("\n=============================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM (Console)     ");
            System.out.println("=============================================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Sort Books by Title (Bubble Sort)");
            System.out.println("---------------------------------------------");
            System.out.println("6. Add Member");
            System.out.println("7. View All Members");
            System.out.println("8. Delete Member");
            System.out.println("---------------------------------------------");
            System.out.println("9. Borrow Book");
            System.out.println("10. Return Book");
            System.out.println("11. View Waiting List Queue");
            System.out.println("12. Exit");
            System.out.println("=============================================");
            System.out.print("Enter your choice: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bId = scanner.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    library.addBook(bId, title, author);
                    break;
                case 2:
                    library.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to delete: ");
                    String delBookId = scanner.nextLine();
                    library.deleteBook(delBookId);
                    break;
                case 4:
                    System.out.print("Enter book title or keyword to search: ");
                    String sTitle = scanner.nextLine();
                    library.searchBook(sTitle);
                    break;
                case 5:
                    library.bubbleSortBooks();
                    break;
                case 6:
                    System.out.print("Enter Member ID: ");
                    String mId = scanner.nextLine();
                    System.out.print("Enter Member Name: ");
                    String mName = scanner.nextLine();
                    library.addMember(mId, mName);
                    break;
                case 7:
                    library.viewMembers();
                    break;
                case 8:
                    System.out.print("Enter Member ID to delete: ");
                    String delMemId = scanner.nextLine();
                    library.deleteMember(delMemId);
                    break;
                case 9:
                    System.out.print("Enter Book ID to borrow: ");
                    String borrowBId = scanner.nextLine();
                    System.out.print("Enter Borrower's Name: ");
                    String borrower = scanner.nextLine();
                    library.borrowBook(borrowBId, borrower);
                    break;
                case 10:
                    System.out.print("Enter Book ID to return: ");
                    String returnBId = scanner.nextLine();
                    library.returnBook(returnBId);
                    break;
                case 11:
                    library.viewWaitingList();
                    break;
                case 12:
                    System.out.println("Exiting System. Thank you!");
                    break;
                default:
                    System.out.println("Invalid input! Please enter a number between 1 and 12.");
            }
        } while (choice != 12);

        scanner.close();
    }
}