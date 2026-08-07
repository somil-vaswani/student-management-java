import java.util.Scanner;

public class LibrarySystem {
    private String[] bookTitles; // Stores the titles of the books
    private String[] bookAuthors; // Stores the authors of the books
    private String[] bookIsbns; // Stores the ISBN numbers of the books
    private boolean[] bookAvailability; // Tracks whether each book is available or not
    private int bookCount; // Keeps track of the number of books added to the system

    // Arrays to store member information
    private String[] memberNames; // Stores the names of the members
    private String[] memberIds; // Stores the membership IDs of the members
    private Book[][] memberBorrowedBooks; // Stores the books borrowed by each member
    private int[] borrowedBookCount; // Tracks the number of books borrowed by each member
    private int memberCount; // Keeps track of the number of members registered in the system

    // Constants
    private static final int MAX_BOOKS = 100; // Maximum number of books the library can hold
    private static final int MAX_MEMBERS = 50; // Maximum number of members the library can have
    private static final int MAX_BORROWED_BOOKS = 5; // Maximum number of books a member can borrow at a time

    // Constructor to initialize arrays and variables
    public LibrarySystem() { 
        // Initialize book arrays 
        bookTitles = new String[MAX_BOOKS]; 
        bookAuthors = new String[MAX_BOOKS]; 
        bookIsbns = new String[MAX_BOOKS]; 
        bookAvailability = new boolean[MAX_BOOKS]; 
        bookCount = 0; 
 
        // Initialize member arrays 
        memberNames = new String[MAX_MEMBERS]; 
        memberIds = new String[MAX_MEMBERS]; 
        memberBorrowedBooks = new Book[MAX_MEMBERS][MAX_BORROWED_BOOKS]; 
        borrowedBookCount = new int[MAX_MEMBERS]; 
        memberCount = 0; 
    }

    // Method to add a new book to the library
    public void addBook(String title, String author, String isbn) {
        if (bookCount >= MAX_BOOKS) { // Check if the library has reached its book capacity
            System.out.println("Cannot add more books. Library capacity reached.");
            return;
        }
        bookTitles[bookCount] = title; // Store the book's title
        bookAuthors[bookCount] = author; // Store the book's author
        bookIsbns[bookCount] = isbn; // Store the book's ISBN
        bookAvailability[bookCount] = true; // Set the book's availability to true (available)
        bookCount++; // Increment the book count
        System.out.println("Book added: " + title);
    }

    // Method to register a new member in the library
    public void registerMember(String name, String memberId) { 
        if (memberCount >= MAX_MEMBERS) { // Check if the library has reached its member capacity 
            System.out.println("Cannot register more members. Membership capacity reached."); 
            return; 
        } 
        memberNames[memberCount] = name;         // Store the member's name 
        memberIds[memberCount] = memberId;       // Store the member's ID 
        borrowedBookCount[memberCount] = 0;      // Initialize the borrowed book count for the member to 0 
        memberCount++;                           // Increment the member count 
        System.out.println("Member registered: " + name); 
    }

    // Method to borrow a book from the library
    public boolean borrowBook(String memberId, String isbn) { 
        int memberIndex = findMemberIndex(memberId); // Find the member by ID 
        int bookIndex = findBookIndex(isbn);         // Find the book by ISBN 
 
        // Check if the member or book exists 
        if (memberIndex == -1 || bookIndex == -1) { 
            System.out.println("Borrowing failed. Member or book not found."); 
            return false; 
        } 
 
        // Check if the member has already borrowed the maximum number of books 
        if (borrowedBookCount[memberIndex] >= MAX_BORROWED_BOOKS) { 
            System.out.println("Cannot borrow more books. Maximum limit reached."); 
            return false; 
        } 
 
        // Check if the book is available 
        if (!bookAvailability[bookIndex]) { 
            System.out.println("Book is currently unavailable."); 
            return false; 
        } 
        // Borrow the book 
        memberBorrowedBooks[memberIndex][borrowedBookCount[memberIndex]++] =  
            new Book(bookTitles[bookIndex], bookAuthors[bookIndex], bookIsbns[bookIndex]); 
        bookAvailability[bookIndex] = false; // Mark the book as unavailable 
        System.out.println("Book borrowed: " + bookTitles[bookIndex]); 
        return true; 
    }

    // Method to return a borrowed book to the library
    public void returnBook(String memberId, String isbn) { 
        int memberIndex = findMemberIndex(memberId); // Find the member by ID 
        int bookIndex = findBookIndex(isbn);         // Find the book by ISBN 
 
        // Check if the member or book exists 
        if (memberIndex == -1 || bookIndex == -1) { 
            System.out.println("Returning failed. Member or book not found."); 
            return; 
        } 
 
        // Find the book in the member's borrowed books list 
        for (int i = 0; i < borrowedBookCount[memberIndex]; i++) { 
            if (memberBorrowedBooks[memberIndex][i].getIsbn().equals(isbn)) { 
                // Return the book 
                memberBorrowedBooks[memberIndex][i] =  
                    memberBorrowedBooks[memberIndex][--borrowedBookCount[memberIndex]]; 
                memberBorrowedBooks[memberIndex][borrowedBookCount[memberIndex]] = null; 
                bookAvailability[bookIndex] = true; // Mark the book as available 
                System.out.println("Book returned: " + bookTitles[bookIndex]); 
                return; 
            } } 
  System.out.println("Returning failed. Book not found in member's borrowed list."); 
    }

    // Helper method to find a member by their ID
    private int findMemberIndex(String memberId) {
        for (int i = 0; i < memberCount; i++) {
            if (memberIds[i].equals(memberId)) {
                return i;
            }
        }
        return -1; // Return -1 if the member is not found
    }

    // Helper method to find a book by its ISBN
    private int findBookIndex(String isbn) {
        for (int i = 0; i < bookCount; i++) {
            if (bookIsbns[i].equals(isbn)) {
                return i;
            }
        }
        return -1; // Return -1 if the book is not found
    }

    // Inner class to represent a Book
    private class Book {
        @SuppressWarnings("unused")
        private String title;
        @SuppressWarnings("unused")
        private String author;
        private String isbn;

        public Book(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        public String getIsbn() {
            return isbn;
        }
    }

    public static void main(String[] args) { 
        LibrarySystem library = new LibrarySystem();  // Create a new instance of the library system 
        Scanner scanner = new Scanner(System.in);     // Create a scanner to read user input 
        String choice;                                // Variable to store the user's menu choice 
 
        // Main loop to display the menu and handle user input 
        do { 
            System.out.println("\nLibrary Management System:"); 
            System.out.println("1. Add Book"); 
            System.out.println("2. Register Member"); 
            System.out.println("3. Borrow Book"); 
            System.out.println("4. Return Book"); 
            System.out.println("5. Exit"); 
            System.out.print("Enter your choice: "); 
            choice = scanner.nextLine(); // Read the user's menu choice 
 
            // Handle the user's choice 
            switch (choice) { 
                case "1": 
                    // Add a new book 
                    System.out.print("Enter book title: "); 
                    String title = scanner.nextLine(); 
                    System.out.print("Enter book author: "); 
                    String author = scanner.nextLine(); 
                    System.out.print("Enter book ISBN: "); 
                    String isbn = scanner.nextLine(); 
                    library.addBook(title, author, isbn); 
                    break; 
                case "2": 
                    // Register a new member 
                    System.out.print("Enter member name: "); 
                    String name = scanner.nextLine(); 
                    System.out.print("Enter member ID: "); 
                    String memberId = scanner.nextLine(); 
                    library.registerMember(name, memberId); 
                    break; 
                case "3": 
                    // Borrow a book 
                    System.out.print("Enter member ID: "); 
                    String borrowMemberId = scanner.nextLine(); 
                    System.out.print("Enter book ISBN: "); 
                    String borrowIsbn = scanner.nextLine(); 
                    library.borrowBook(borrowMemberId, borrowIsbn); 
                    break; 
                case "4": 
                    // Return a book 
                    System.out.print("Enter member ID: "); 
                    String returnMemberId = scanner.nextLine(); 
                    System.out.print("Enter book ISBN: "); 
                    String returnIsbn = scanner.nextLine(); 
                    library.returnBook(returnMemberId, returnIsbn); 
                    break; 
                case "5": 
                    // Exit the system 
                    System.out.println("Exiting the system. Goodbye!"); 
                    break; 
                default :
                    System.out.println("Invalid choice. Please try again."); 
            }}  
while (!choice.equals("5")); 
scanner.close(); 
    }
}
