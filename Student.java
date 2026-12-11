public class Student extends Member {

    private final int grade;

    public Student(int id, String name, int grade) {
        super(id, name);

        if (grade < 1 || grade > 12)
            throw new IllegalArgumentException("Grade must be 1-12");

        this.grade = grade;
    }

    @Override
    public String getTypeName() {
        return "Student";
    }

    @Override
    public int getBorrowingLimit() {
        return 3;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}