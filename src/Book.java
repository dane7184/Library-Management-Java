public class Book {

    static int autoId = 1;

    private int id;
    private String title;
    private Author author;
    private int publishedYear;
    private String status;

    public Book(String title, Author author, int publishedYear, String status) {
        this.id = autoId++;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    void displayBook() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author.getName());
        System.out.println("Author Year Active: " + author.getYearActive());
        System.out.println("Published Year: " + publishedYear);
        System.out.println("Status: " + status);
    }
}
