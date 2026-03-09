import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Inventory {

    // Helper class to keep a Book and its quantities in main and borrowed inventories
    private static class InventoryEntry {
        Book book;
        int availableQuantity;
        int borrowedQuantity;

        InventoryEntry(Book book, int qty) {
            this.book = book;
            this.availableQuantity = qty;
            this.borrowedQuantity = 0;
        }
    }

    private final List<InventoryEntry> entries;

    public Inventory() {
        this.entries = new ArrayList<>();
    }

    // Add a new book or increase quantity if ID already exists
    public void addBook(Book book, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1. Book not added.");
            return;
        }
        InventoryEntry existing = findEntryById(book.getId());
        if (existing != null) {
            existing.availableQuantity += quantity;
            System.out.println("Book already exists. Increased available quantity by " + quantity + ".");
        } else {
            entries.add(new InventoryEntry(book, quantity));
            System.out.println("Book added to the library.");
        }
    }

    // Borrow one copy of a book by id
    public void borrowBook(String id) {
        InventoryEntry entry = findEntryById(id);
        if (entry == null) {
            System.out.println("Book not found.");
            return;
        }
        if (entry.availableQuantity <= 0) {
            System.out.println("Book is currently not available for borrowing.");
            return;
        }
        entry.availableQuantity--;
        entry.borrowedQuantity++;
        System.out.println("Book successfully borrowed.");
    }

    // Return one copy of a book by id
    public void returnBook(String id) {
        InventoryEntry entry = findEntryById(id);
        if (entry == null) {
            System.out.println("Book not found in inventory.");
            return;
        }
        if (entry.borrowedQuantity <= 0) {
            System.out.println("This book is not currently recorded as borrowed.");
            return;
        }
        entry.borrowedQuantity--;
        entry.availableQuantity++;
        System.out.println("Book successfully returned.");
    }

    // Print all available books (availableQuantity > 0)
    public void printAll() {
        boolean any = false;
        for (InventoryEntry e : entries) {
            if (e.availableQuantity > 0) {
                e.book.printBookInfo();
                System.out.println("Available quantity: " + e.availableQuantity);
                any = true;
            }
        }
        if (!any) {
            System.out.println("No books currently available in the main inventory.");
        }
    }

    // Search by title (partial, case-insensitive) in main inventory (shows available copies)
    public void searchByTitle(String titleQuery) {
        String q = titleQuery.toLowerCase(Locale.ROOT).trim();
        boolean found = false;
        for (InventoryEntry e : entries) {
            if (e.availableQuantity > 0 && e.book.getTitle().toLowerCase(Locale.ROOT).contains(q)) {
                e.book.printBookInfo();
                System.out.println("Available quantity: " + e.availableQuantity);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    // Helper: find entry by book id
    private InventoryEntry findEntryById(String id) {
        for (InventoryEntry e : entries) {
            if (e.book.getId().equals(id)) return e;
        }
        return null;
    }

    // Get total number of distinct books available (with availableQuantity > 0)
    public int getMainInventoryCount() {
        int count = 0;
        for (InventoryEntry e : entries) {
            if (e.availableQuantity > 0) count++;
        }
        return count;
    }
}
