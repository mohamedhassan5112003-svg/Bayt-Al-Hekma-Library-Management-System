public abstract class Member {

    private final int membershipId;
    private final String name;
    private int heldCount;

    public Member(int id, String name) {
        if (id <= 0 || name == null || name.isBlank())
            throw new IllegalArgumentException("Invalid member");

        this.membershipId = id;
        this.name = name;
        this.heldCount = 0;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public abstract String getTypeName();
    public abstract int getBorrowingLimit();

    public String getExtraDetail() {
        return "";
    }

    public boolean canBorrow() {
        return heldCount < getBorrowingLimit();
    }

    public void addBorrowed() {
        heldCount++;
    }

    public void removeBorrowed() {
        if (heldCount > 0)
            heldCount--;
    }

    public String getSummary() {
        return getTypeName() + " | ID: " + membershipId
                + " | Name: " + name
                + " | " + getExtraDetail()
                + " | Held: " + heldCount
                + "/" + getBorrowingLimit();
    }
}
