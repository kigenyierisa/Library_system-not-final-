/** Book - 14-day loan, 500 UGX per late day. */
public class Book extends LibraryItem {

    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);                       // reuse parent validation
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getAuthor() { return author; }

    // @Override = "I am replacing the abstract method I inherited from LibraryItem".
    @Override public String getType()           { return "Book"; }
    @Override public int getLoanDays()          { return 14; }
    @Override public double getLateFeePerDay()  { return 500; }

    @Override
    public String describe() {
        return "Book '" + getTitle() + "' by " + author
                + " - loan " + getLoanDays() + " days";
    }
}
