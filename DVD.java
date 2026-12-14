/** DVD - 3-day loan, 1000 UGX per late day. */
public class DVD extends LibraryItem {

    private final int durationMinutes;

    public DVD(String id, String title, int durationMinutes) {
        super(id, title);
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive.");
        }
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override public String getType()           { return "DVD"; }
    @Override public int getLoanDays()          { return 3; }
    @Override public double getLateFeePerDay()  { return 1000; }

    @Override
    public String describe() {
        return "DVD '" + getTitle() + "' (" + durationMinutes + " min)"
                + " - loan " + getLoanDays() + " days";
    }
}
