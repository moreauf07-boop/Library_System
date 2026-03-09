import java.util.InputMismatchException;
import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        addBookFlow(scanner, inventory);
                        break;
                    case "2":
                        borrowBookFlow(scanner, inventory);
                        break;
                    case "3":
                        returnBookFlow(scanner, inventory);
                        break;
                    case "4":
                        searchByTitleFlow(scanner, inventory);
                        break;
                    case "5":
                        inventory.printAll();
                        break;
                    case "6":
                        System.out.println("Exiting the program. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose a number between 1 and 6.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid input type. Please try again.");
                scanner.nextLine(); // clear buffer if needed
            } catch (NumberFormatException nfe) {
                System.out.println("Number expected but not provided. Please try again.");
            } catch (Exception ex) {
                System.out.println("An unexpected error occurred: " + ex.getMessage());
            }

            System.out.println(); // blank line for readability
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1. Add Book\t3. Return Book\t5. Print All Books");
        System.out.println("2. Borrow Book\t4. Search by Title\t6. Exit");
    }

    private static void addBookFlow(Scanner scanner, Inventory inventory) {
        System.out.println("Enter book details.");

        System.out.print("ID (unique): ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID cannot be empty. Aborting add.");
            return;
        }

        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty. Aborting add.");
            return;
        }

        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("Author cannot be empty. Aborting add.");
            return;
        }

        System.out.print("ISBN number: ");
        String isbn = scanner.nextLine().trim();
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty. Aborting add.");
            return;
        }

        System.out.print("Number of pages: ");
        String pagesStr = scanner.nextLine().trim();
        int pages;
        try {
            pages = Integer.parseInt(pagesStr);
            if (pages <= 0) {
                System.out.println("Pages must be a positive integer. Aborting add.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number for pages. Aborting add.");
            return;
        }

        System.out.print("Quantity to add: ");
        String qtyStr = scanner.nextLine().trim();
        int qty;
        try {
            qty = Integer.parseInt(qtyStr);
            if (qty <= 0) {
                System.out.println("Quantity must be at least 1. Aborting add.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Aborting add.");
            return;
        }

        Book book = new Book(id, title, author, isbn, pages);
        inventory.addBook(book, qty);
    }

    private static void borrowBookFlow(Scanner scanner, Inventory inventory) {
        System.out.print("Enter the ID of the book to borrow: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID cannot be empty.");
            return;
        }
        inventory.borrowBook(id);
    }

    private static void returnBookFlow(Scanner scanner, Inventory inventory) {
        System.out.print("Enter the ID of the book to return: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID cannot be empty.");
            return;
        }
        inventory.returnBook(id);
    }

    private static void searchByTitleFlow(Scanner scanner, Inventory inventory) {
        System.out.print("Enter full or partial title to search: ");
        String query = scanner.nextLine().trim();
        if (query.isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }
        inventory.searchByTitle(query);
    }
}
