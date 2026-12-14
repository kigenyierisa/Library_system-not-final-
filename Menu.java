import java.util.Scanner;

/**
 * Menu - lets you use the library yourself by typing options.
 * Run with:  java Menu
 *
 * This class has no new OOP rules of its own. It only asks questions and
 * passes the answers to Library, which still enforces every rule.
 */
public class Menu {

    private static final Scanner in = new Scanner(System.in);
    private static final Library lib = new Library("UCU Library");

    public static void main(String[] args) {
        loadSampleData();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = ask("Choose an option: ");

            // Any rule broken inside Library/Member/Item is thrown as an exception.
            // We catch it here and print the message instead of crashing.
            try {
                switch (choice) {
                    case "1":
                        lib.printCatalogue();
                        break;
                    case "2":
                        addItem();
                        break;
                    case "3":
                        lib.addMember(new Member(ask("New member ID: "), ask("Name: ")));
                        System.out.println("Member added.");
                        break;
                    case "4":
                        String memberId = ask("Member ID: ");
                        String itemId = ask("Item ID: ");
                        lib.borrowItem(memberId, itemId);
                        System.out.println("Borrowed.");
                        break;
                    case "5":
                        String mId = ask("Member ID: ");
                        String iId = ask("Item ID: ");
                        int days = askInt("Days the item was kept: ");
                        double fee = lib.returnItem(mId, iId, days);
                        System.out.println("Returned. Late fee: UGX " + fee);
                        break;
                    case "6":
                        Member payer = lib.findMember(ask("Member ID: "));
                        payer.payFine(askInt("Amount to pay (UGX): "));
                        System.out.println("Paid. " + payer);
                        break;
                    case "7":
                        showMember();
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Not allowed: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println("===== " + lib.getName() + " =====");
        System.out.println("1. List all items");
        System.out.println("2. Add an item (book / magazine / DVD)");
        System.out.println("3. Add a member");
        System.out.println("4. Borrow an item");
        System.out.println("5. Return an item");
        System.out.println("6. Pay a fine");
        System.out.println("7. Show a member");
        System.out.println("0. Exit");
    }

    /** Asks which kind of item, then creates the matching subclass. */
    private static void addItem() {
        String type = ask("Type (1 = Book, 2 = Magazine, 3 = DVD): ");
        String id = ask("Item ID: ");
        String title = ask("Title: ");
        LibraryItem item;                       // parent type, holds any subclass
        switch (type) {
            case "1": item = new Book(id, title, ask("Author: ")); break;
            case "2": item = new Magazine(id, title, askInt("Issue number: ")); break;
            case "3": item = new DVD(id, title, askInt("Duration in minutes: ")); break;
            default: throw new IllegalArgumentException("Type must be 1, 2 or 3.");
        }
        lib.addItem(item);
        System.out.println("Added: " + item.describe());
    }

    private static void showMember() {
        Member m = lib.findMember(ask("Member ID: "));
        System.out.println(m);
        for (LibraryItem item : m.getBorrowedItems()) {
            System.out.println("   holding: " + item.getTitle() + " (" + item.getType() + ")");
        }
    }

    // ---------- small helpers for reading input ----------
    private static String ask(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) return "0";      // input ended: behave like "Exit"
        return in.nextLine().trim();
    }

    /** Keeps asking until the user types a whole number. */
    private static int askInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(ask(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
    }

    private static void loadSampleData() {
        lib.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        lib.addItem(new Book("B002", "Things Fall Apart", "Chinua Achebe"));
        lib.addItem(new Magazine("M001", "National Geographic", 245));
        lib.addItem(new DVD("D001", "The Lion King", 88));
        lib.addMember(new Member("S001", "Amina"));
        lib.addMember(new Member("S002", "Brian"));
    }
}
