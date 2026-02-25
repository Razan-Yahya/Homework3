public class Book {

    private String title;
    private String author;
    private int copies;

    public Book(String title, String author, int copies) {
        this.title = title;
        this.author = author;
        this.copies = copies;
    }

    public String getTitle() {
        return title;
    }

    public void borrowBook() {
        if (copies > 0) {
            copies--;
        }
    }

    public void returnBook() {
        copies++;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + copies + " copies)";
    }
}