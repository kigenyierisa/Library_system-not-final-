import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Member - a person registered with the library.
 *
 * Relationship: a Member is ASSOCIATED with 0..3 LibraryItems at a time
 * (the items they currently have on loan).
 */

//setting up the member.
public class Member {

    public static final int MAX_ITEMS = 3;

    private final String memberId;
    private final String name;
    private final List<LibraryItem> borrowedItems = new ArrayList<>();
    private double outstandingFines = 0;

    public Member(String memberId, String name) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.memberId = memberId.trim();
        this.name = name.trim();
    }

//checking what a member holds and what they can borrow.
    public String getMemberId()          { return memberId; }
    public String getName()              { return name; }
    public double getOutstandingFines()  { return outstandingFines; }

    /** Read-only view so outsiders cannot add/remove items behind our back. */
    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }

    public boolean canBorrow() {
        return borrowedItems.size() < MAX_ITEMS && outstandingFines == 0;
    }

    // Package-private (no 'public'): code outside this package can't call these.
    // Library is meant to be the one that does, so the borrowing rules stay in one place.
    //adding items.
    void addItem(LibraryItem item) {
        if (borrowedItems.size() >= MAX_ITEMS) {
            throw new IllegalStateException(name + " has reached the limit of " + MAX_ITEMS + " items.");
        }
        if (outstandingFines > 0) {
            throw new IllegalStateException(name + " must pay fines of UGX " + outstandingFines + " first.");
        }
        borrowedItems.add(item);
    }

    //removing items.
    void removeItem(LibraryItem item) {
        if (!borrowedItems.remove(item)) {
            throw new IllegalStateException(name + " does not have '" + item.getTitle() + "'.");
        }
    }

    //handling fines.
    void addFine(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Fine cannot be negative.");
        }
        outstandingFines += amount;
    }

    /** Pay some or all of the fine. Overpayment and non-positive amounts are rejected. */
    public void payFine(double amount) {
        if (amount <= 0) { //because payment must be positive
            throw new IllegalArgumentException("Payment must be positive.");
        }
        if (amount > outstandingFines) {
            throw new IllegalArgumentException("Overpayment: you only owe UGX " + outstandingFines + ".");
        }
        outstandingFines -= amount;
    }

    @Override
    public String toString() {
        return String.format("Member %s (%s) - %d item(s), fines UGX %.0f",
                memberId, name, borrowedItems.size(), outstandingFines);
    }
}
