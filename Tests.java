/**
 * Tests - small hand-written test suite (no external libraries needed).
 * Run:  javac *.java  then  java Tests
 */
public class Tests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // ---- Encapsulation / validation ----
        expectError("Empty book title rejected",      () -> new Book("B1", "", "A"));
        expectError("Empty author rejected",          () -> new Book("B1", "T", " "));
        expectError("Negative issue number rejected", () -> new Magazine("M1", "T", -1));
        expectError("Zero DVD duration rejected",     () -> new DVD("D1", "T", 0));
        expectError("Empty member name rejected",     () -> new Member("S1", ""));

        // ---- Inheritance + polymorphism ----
        LibraryItem[] items = {
            new Book("B1", "Book", "Auth"),
            new Magazine("M1", "Mag", 1),
            new DVD("D1", "Dvd", 90)
        };
        check("Book loan = 14 days",     items[0].getLoanDays() == 14);
        check("Magazine loan = 7 days",  items[1].getLoanDays() == 7);
        check("DVD loan = 3 days",       items[2].getLoanDays() == 3);
        check("Book 20 days -> 6 late x 500 = 3000", items[0].calculateLateFee(20) == 3000);
        check("Magazine 10 days -> 3 x 300 = 900",   items[1].calculateLateFee(10) == 900);
        check("DVD 5 days -> 2 x 1000 = 2000",       items[2].calculateLateFee(5) == 2000);
        check("On-time return costs 0",              items[0].calculateLateFee(14) == 0);
        expectError("Negative days rejected", () -> items[0].calculateLateFee(-1));

        // ---- Library rules ----
        Library lib = new Library("Test Lib");
        lib.addItem(new Book("B1", "One", "A"));
        lib.addItem(new Book("B2", "Two", "A"));
        lib.addItem(new Book("B3", "Three", "A"));
        lib.addItem(new Book("B4", "Four", "A"));
        lib.addMember(new Member("S1", "Amina"));
        lib.addMember(new Member("S2", "Brian"));

        lib.borrowItem("S1", "B1");
        check("Borrowed item is unavailable", !lib.findItem("B1").isAvailable());
        expectError("Cannot borrow same item twice", () -> lib.borrowItem("S2", "B1"));

        lib.borrowItem("S1", "B2");
        lib.borrowItem("S1", "B3");
        expectError("4th item exceeds limit of 3", () -> lib.borrowItem("S1", "B4"));
        check("Failed borrow left B4 available", lib.findItem("B4").isAvailable());
        check("Member still has exactly 3 items", lib.findMember("S1").getBorrowedItems().size() == 3);

        expectError("Wrong member cannot return", () -> lib.returnItem("S2", "B1", 1));
        double fee = lib.returnItem("S1", "B1", 20);
        check("Late return charges 3000", fee == 3000);
        check("Fine recorded on member", lib.findMember("S1").getOutstandingFines() == 3000);
        check("Returned item is available again", lib.findItem("B1").isAvailable());
        expectError("Cannot borrow with unpaid fines", () -> lib.borrowItem("S1", "B4"));
        expectError("Cannot return twice", () -> lib.returnItem("S1", "B1", 1));

        Member amina = lib.findMember("S1");
        expectError("Overpayment rejected", () -> amina.payFine(5000));
        expectError("Negative payment rejected", () -> amina.payFine(-1));
        amina.payFine(1000);
        check("Partial payment leaves 2000", amina.getOutstandingFines() == 2000);
        amina.payFine(2000);
        check("Fine fully cleared", amina.getOutstandingFines() == 0);
        lib.borrowItem("S1", "B4");    // allowed again (now holds B2, B3, B4)
        check("Can borrow after paying", !lib.findItem("B4").isAvailable());

        expectError("Duplicate item ID rejected", () -> lib.addItem(new Book("B1", "X", "Y")));
        expectError("Duplicate member ID rejected", () -> lib.addMember(new Member("S1", "Z")));

        // The returned list must be read-only
        expectError("Borrowed list is read-only",
                () -> lib.findMember("S1").getBorrowedItems().clear(), UnsupportedOperationException.class);

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) System.exit(1);
    }

    private static void check(String label, boolean condition) {
        if (condition) { passed++; System.out.println("  PASS  " + label); }
        else           { failed++; System.out.println("  FAIL  " + label); }
    }

    private static void expectError(String label, Runnable action) {
        expectError(label, action, null);
    }

    private static void expectError(String label, Runnable action, Class<? extends Exception> type) {
        try {
            action.run();
            failed++;
            System.out.println("  FAIL  " + label + " (no error thrown)");
        } catch (Exception e) {
            boolean ok = (type == null)
                    ? (e instanceof IllegalArgumentException || e instanceof IllegalStateException)
                    : type.isInstance(e);
            if (ok) { passed++; System.out.println("  PASS  " + label); }
            else    { failed++; System.out.println("  FAIL  " + label + " (wrong error: " + e + ")"); }
        }
    }
}
