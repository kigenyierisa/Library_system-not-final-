/**
 * Shows: polymorphism, a normal borrow/return, a late fee, and
 * every data-integrity rule rejecting bad input.
 */
public class Main {

    public static void main(String[] args) {
        Library lib = new Library("UCU Library");

        // Different subclasses stored through one parent type
        lib.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        lib.addItem(new Book("B002", "Things Fall Apart", "Chinua Achebe"));
        lib.addItem(new Magazine("M001", "National Geographic", 245));
        lib.addItem(new DVD("D001", "The Lion King", 88));

        lib.addMember(new Member("S001", "Amina"));
        lib.addMember(new Member("S002", "Brian"));

        System.out.println("--- 1. POLYMORPHISM: one loop, three behaviours ---");
        lib.printAllDescriptions();

        System.out.println("\n--- 2. Normal borrow ---");
        lib.borrowItem("S001", "B001");
        lib.borrowItem("S001", "D001");
        lib.printCatalogue();

        System.out.println("\n--- 3. On-time return (day 10, book) ---");
        double fee = lib.returnItem("S001", "B001", 10);
        System.out.println("Late fee: UGX " + fee);

        System.out.println("\n--- 4. Late return (DVD kept 6 days, limit 3) ---");
        fee = lib.returnItem("S001", "D001", 6);
        System.out.println("Late fee: UGX " + fee + "  (3 days late x 1000)");
        System.out.println(lib.findMember("S001"));

        System.out.println("\n--- 5. DATA INTEGRITY: bad actions are rejected ---");
        attempt("Borrow while owing fines", () -> lib.borrowItem("S001", "B002"));

        lib.borrowItem("S002", "B002");
        attempt("Borrow an already-borrowed book", () -> lib.borrowItem("S001", "B002"));
        attempt("Return item you never borrowed", () -> lib.returnItem("S001", "B002", 2));
        attempt("Pay more than owed", () -> lib.findMember("S001").payFine(99999));
        attempt("Pay a negative amount", () -> lib.findMember("S001").payFine(-5));
        attempt("Create book with empty title", () -> new Book("B009", "  ", "Someone"));
        attempt("Create magazine with issue -3", () -> new Magazine("M009", "Time", -3));
        attempt("Duplicate item ID", () -> lib.addItem(new Book("B001", "Copy", "X")));
        attempt("Unknown member", () -> lib.borrowItem("S999", "B001"));

        System.out.println("\n--- 6. Pay fine, then borrow again ---");
        lib.findMember("S001").payFine(3000);
        lib.borrowItem("S001", "B001");
        System.out.println(lib.findMember("S001"));

        System.out.println("\nDemo finished. Run Tests.java for the automated test suite.");
    }

    /** Runs an action and prints the rejection message instead of crashing. */
    private static void attempt(String label, Runnable action) {
        try {
            action.run();
            System.out.println("  [!] " + label + " -> ALLOWED (this would be a bug)");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("  [OK] " + label + " -> rejected: " + e.getMessage());
        }
    }
}
