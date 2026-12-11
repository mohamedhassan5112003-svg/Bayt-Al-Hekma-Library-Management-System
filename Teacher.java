public class Teacher extends Member {

    private final String department;

    public Teacher(int id, String name, String department) {
        super(id, name);

        if (department == null || department.isBlank())
            throw new IllegalArgumentException("Invalid department");

        this.department = department;
    }

    @Override
    public String getTypeName() {
        return "Teacher";
    }

    @Override
    public int getBorrowingLimit() {
        return 5;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}
