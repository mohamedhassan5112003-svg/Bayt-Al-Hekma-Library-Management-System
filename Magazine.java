public class Magazine extends LibraryItem {

    private final int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);

        if (issueNumber <= 0)
            throw new IllegalArgumentException("Invalid issue number");

        this.issueNumber = issueNumber;
    }

    @Override
    public String getTypeName() {
        return "Magazine";
    }

    @Override
    public double getDailyLateFee() {
        return 0.25;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}