public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private int borrowerId;

    public LibraryItem(int id, String title) {
        if (id <= 0 || title == null || title.isBlank())
            throw new IllegalArgumentException("Invalid item details");

        this.catalogueId = id;
        this.title = title;
        this.borrowerId = 0;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public abstract String getTypeName();
    public abstract double getDailyLateFee();
    public abstract String getExtraDetail();

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable())
            return false;

        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (borrowerId != memberId)
            return false;

        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0)
            throw new IllegalArgumentException("Invalid days");

        return daysLate * getDailyLateFee();
    }

    public String getSummary() {
        String status = isAvailable()
                ? "Available"
                : "Borrowed by member ID: " + borrowerId;

        return getTypeName() + " | ID: " + catalogueId
                + " | Title: " + title
                + " | " + getExtraDetail()
                + " | " + status;
    }
}
