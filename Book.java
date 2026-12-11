public class Book extends LibraryItem {

    private final String author;

    public Book(int id, String title, String author) {
        super(id, title);

        if (author == null || author.isBlank())
            throw new IllegalArgumentException("Invalid author");

        this.author = author;
    }

    @Override
    public String getTypeName() {
        return "Book";
    }

    @Override
    public double getDailyLateFee() {
        return 0.50;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}