public class DVD extends LibraryItem {

    private final int durationMinutes;

    public DVD(int id, String title, int duration) {
        super(id, title);

        if (duration <= 0)
            throw new IllegalArgumentException("Invalid duration");

        this.durationMinutes = duration;
    }

    @Override
    public String getTypeName() {
        return "DVD";
    }

    @Override
    public double getDailyLateFee() {
        return 1.00;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}