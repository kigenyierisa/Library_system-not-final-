/**
 * LibraryItem - abstract base class for everything the library can lend.
 *
 * OOP concepts shown here:
 *  - Encapsulation : all fields are private, accessed only through methods.
 *  - Abstraction   : subclasses must supply getType(), getLoanDays() and
 *                    getLateFeePerDay(); callers never see how.
 *  - Inheritance   : Book, Magazine and DVD extend this class and reuse
 *                    the shared borrow/return logic written once here.
 */
public abstract class LibraryItem {

    private final String id;
    private final String title;
    private Member borrower;          // null means the item is available

    // 'protected' = only subclasses can call this. Book/Magazine/DVD reach it with super(...).
    // Validating here means every item type gets the same checks for free.
    protected LibraryItem(String id, String title) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Item title cannot be empty.");
        }
        this.id = id.trim();
        this.title = title.trim();
    }

    // ---------- Getters (controlled read access) ----------
    public String getId()       { return id; }
    public String getTitle()    { return title; }
    public Member getBorrower() { return borrower; }
    public boolean isAvailable() { return borrower == null; }

    // ---------- Shared behaviour (written once, reused by all subclasses) ----------
    /** Marks the item as lent to a member. Illegal if it is already lent out. */
    // No 'public' here on purpose (package-private): outside code can't call it directly,
    // it is meant to be used through Library.borrowItem(), which checks the rules first.
    void checkOutTo(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (!isAvailable()) {
            throw new IllegalStateException("'" + title + "' is already borrowed.");
        }
        this.borrower = member;
    }

    /** Marks the item as returned. Illegal if it was not borrowed. */
    void checkIn() {
        if (isAvailable()) {
            throw new IllegalStateException("'" + title + "' was not borrowed.");
        }
        this.borrower = null;
    }

    /** Late fee for keeping the item 'daysKept' days. Same formula for every type. */
    public double calculateLateFee(int daysKept) {
        if (daysKept < 0) {
            throw new IllegalArgumentException("Days kept cannot be negative.");
        }
        // POLYMORPHISM: getLoanDays() and getLateFeePerDay() are not fixed here. Java runs the
        // version belonging to the real object (Book = 14 days, DVD = 3 days) when the program runs.
        int daysLate = Math.max(0, daysKept - getLoanDays());   // max() stops a negative "late" value
        return daysLate * getLateFeePerDay();
    }

    // ---------- Abstract methods (each subclass decides) ----------
    // No body here: this class only says WHAT every item must provide.
    // Each subclass says HOW (that is why LibraryItem can't be created with 'new').
    public abstract String getType();
    public abstract int getLoanDays();
    public abstract double getLateFeePerDay();   // in UGX

    /** Polymorphic description: subclasses add their own details. */
    public abstract String describe();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", id, title, getType(),
                isAvailable() ? "Available" : "Borrowed by " + borrower.getName());
    }
}
