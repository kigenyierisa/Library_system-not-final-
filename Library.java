import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Library - the controller class.
 *
 * Relationship: Library AGGREGATES LibraryItems and Members. It holds them,
 * but an item or member is a real-world thing that is not "destroyed"
 * if the Library object goes away.
 */
public class Library {

    private final String name;
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    public Library(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Library name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() { return name; }

    // ---------- Registration ----------
    public void addItem(LibraryItem item) {
        if (item == null) throw new IllegalArgumentException("Item cannot be null.");
        if (items.containsKey(item.getId())) {
            throw new IllegalArgumentException("Duplicate item ID: " + item.getId());
        }
        items.put(item.getId(), item);
    }

    public void addMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Member cannot be null.");
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("Duplicate member ID: " + member.getMemberId());
        }
        members.put(member.getMemberId(), member);
    }

    public LibraryItem findItem(String id) {
        LibraryItem item = items.get(id);
        if (item == null) throw new IllegalArgumentException("No item with ID: " + id);
        return item;
    }

    public Member findMember(String id) {
        Member m = members.get(id);
        if (m == null) throw new IllegalArgumentException("No member with ID: " + id);
        return m;
    }

    // ---------- Borrow an item ----------
    public void borrowItem(String memberId, String itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        // Validate everything BEFORE changing anything, so a failure
        // never leaves the system half-updated (data integrity).
        if (!item.isAvailable()) {
            throw new IllegalStateException("'" + item.getTitle() + "' is already borrowed.");
        }
        member.addItem(item);         // throws if limit reached or fines unpaid
        item.checkOutTo(member);      // cannot fail now: availability checked above
    }

    //returning items and calculating late fines
    /**
     * Returns an item. 'daysKept' is how many days the member had it.
     * Any late fee is added to the member's outstanding fines.
     * @return the late fee charged (0 if on time)
     */
    public double returnItem(String memberId, String itemId, int daysKept) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (item.getBorrower() != member) {
            throw new IllegalStateException(member.getName() + " did not borrow '" + item.getTitle() + "'.");
        }
        // POLYMORPHISM: no "if it's a Book... else if it's a DVD...". We just ask the item,
        // and each type works out its own fee.
        double fee = item.calculateLateFee(daysKept);
        item.checkIn();
        member.removeItem(item);
        if (fee > 0) member.addFine(fee);
        return fee;
    }

    // ---------- Reports ----------
    /** Polymorphism: one loop, three different describe() behaviours. */
    // 'items' holds LibraryItem references, but the objects inside are Books, Magazines and DVDs.
    public void printCatalogue() {
        System.out.println("=== " + name + " catalogue ===");
        for (LibraryItem item : items.values()) {
            System.out.println("  " + item);
        }
    }

    public void printAllDescriptions() {
        for (LibraryItem item : items.values()) {
            System.out.println("  " + item.describe());
        }
    }

    public int getItemCount()   { return items.size(); }
    public int getMemberCount() { return members.size(); }
}
