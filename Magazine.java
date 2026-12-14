/** Magazine - shorter 7-day loan, 300 UGX per late day. */
public class Magazine extends LibraryItem {

    private final int issueNumber;

    public Magazine(String id, String title, int issueNumber) {
        super(id, title);
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be positive.");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }

    @Override public String getType()           { return "Magazine"; }
    @Override public int getLoanDays()          { return 7; }
    @Override public double getLateFeePerDay()  { return 300; }

    @Override
    public String describe() {
        return "Magazine '" + getTitle() + "' issue #" + issueNumber
                + " - loan " + getLoanDays() + " days";
    }
}
