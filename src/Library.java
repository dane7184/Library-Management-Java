import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Library {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";

    Scanner sc = new Scanner(System.in);
    String name;
    String address;
    LocalDateTime date = LocalDateTime.now();
    DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    String customFormatted = date.format(formatDate);
    boolean isActive = false;
    private Book[] books = new Book[100];
    private int bookCount = 0;

    CheckValidation checkValidation = new CheckValidation();

    public Library() {
        books[0] = new Book("Iron-Man", new Author("Stan Lee", "1922-2018"), 2008, "Unavailable" );
        books[1] = new Book("Spider-Man", new Author("Stan Lee", "1922-2018"), 2002,  "Unavailable" );
        books[2] = new Book("Loki S1", new Author("Michael Waldron ", "1987-2026"), 2021,  "Available" );
        books[3] = new Book("Moon Knight", new Author("Doug Moench", "1948-2026"), 2022,   "Available" );
        books[4] = new Book("Avatar", new Author("James Cameron", "1954-2026"), 2009,  "Available" );
        bookCount = 5;
    }

    void createLibrary() {
        String regex = "^[A-Za-z ]+$";
        Pattern pattern = Pattern.compile(regex);

        do {
            System.out.print("Enter Library name: ");
            name = sc.nextLine().toUpperCase();

            if (!pattern.matcher(name).matches()) {
                System.out.println(ANSI_RED + "Name must input only letters and spaces." + ANSI_RESET);
            }

        } while (!pattern.matcher(name).matches());

        do {
            System.out.print("Enter Library address: ");
            address = sc.nextLine().toUpperCase();;

            if (!pattern.matcher(address).matches()) {
                System.out.println(ANSI_RED + "Address must input only letters and spaces." + ANSI_RESET);
            }

        } while (!pattern.matcher(address).matches());

        isActive = true;

        System.out.println("\n" + name + " Library is created at " + address +
                " successfully on " + customFormatted);
    }

    void addBook() {
        needAdd:
        while (true) {
            if (bookCount >= books.length) {
                System.out.println("Library is full!");
                return;
            }

            String title = checkValidation.checkTitle();
            String authorName = checkValidation.checkAuthorName();
            String yearActive = checkValidation.checkYearActive();

            String[] years = yearActive.split("-");
            int startYear = Integer.parseInt(years[0]);
            int endYear = Integer.parseInt(years[1]);

            Author author = new Author(authorName, yearActive);
            int publishedYear = checkValidation.checkYear(startYear, endYear);

            books[bookCount] = new Book(title, author, publishedYear, ANSI_GREEN + "Available" + ANSI_RESET);
            Book book = books[bookCount];
            bookCount++;

            System.out.println(ANSI_GREEN + "\nBook Added Successfully!" + ANSI_RESET);
            book.displayBook();

            System.out.print("Do you want to add more books? (Yes/No): ");
            String option = sc.nextLine().trim().toLowerCase();
            if (option.equalsIgnoreCase("YES") || option.equalsIgnoreCase("Y")) {
                continue needAdd;
            } else if (option.equalsIgnoreCase("NO") || option.equalsIgnoreCase("N")) {
                break;
            }
            break;
        }
    }

    void showAllBooks() {
        int page = 1;
        int pageSize = 3;
        int startIndex = (page - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, bookCount);

        if (startIndex >= bookCount) {
            System.out.println("No more books.");
            return;
        }

        Table table = new Table(5, BorderStyle.UNICODE_HEAVY_BOX_WIDE, ShownBorders.ALL);
        table.addCell("ID");
        table.addCell("Title");
        table.addCell("Author");
        table.addCell("Published Year");
        table.addCell("Status");

        for (int i = 0; i < endIndex; i++) {
            Book b = books[i];
            table.addCell(String.valueOf(books[i].getId()));
            table.addCell(b.getTitle());
            table.addCell(b.getAuthor().getName());
            table.addCell(String.valueOf(b.getPublishedYear()));
            String status = b.getStatus();
            if (status.equalsIgnoreCase("Available")) {
                status = ANSI_GREEN + status + ANSI_RESET;
            } else {
                status = ANSI_RED + status + ANSI_RESET;
            }
            table.addCell(status);
        }

        System.out.println("First Page " + page);
        System.out.println(table.render());
    }

    void showLastBook() {
        int pageSize = 3;

        if (bookCount == 0) {
            System.out.println("No books in library.");
            return;
        }

        int startIndex = Math.max(bookCount - pageSize, 0);
        int endIndex = bookCount;

        Table table = new Table(5, BorderStyle.UNICODE_HEAVY_BOX_WIDE, ShownBorders.ALL);
        table.addCell("ID");
        table.addCell("Title");
        table.addCell("Author");
        table.addCell("Published Year");
        table.addCell("Status");

        for (int i = startIndex; i < endIndex; i++) {
            Book b = books[i];
            table.addCell(String.valueOf(b.getId()));
            table.addCell(b.getTitle());
            table.addCell(b.getAuthor().getName());
            table.addCell(String.valueOf(b.getPublishedYear()));
            String status = b.getStatus();
            if (status.equalsIgnoreCase("Available")) {
                status = ANSI_GREEN + status + ANSI_RESET;
            } else {
                status = ANSI_RED + status + ANSI_RESET;
            }
            table.addCell(status);
        }

        System.out.println("Last Page Books");
        System.out.println(table.render());
    }

    void showBookByStatus(String status) {
        int page = 1;
        int pageSize = 3;

        int count = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No books with status: " + status);
            return;
        }

        Book[] filtered = new Book[count];
        int index = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getStatus().equalsIgnoreCase(status)) {
                filtered[index++] = books[i];
            }
        }

        int startIndex = (page - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, filtered.length);

        if (startIndex >= filtered.length) {
            System.out.println(ANSI_RED + "No more books." + ANSI_RESET);
            return;
        }
        Table table = new Table(5, BorderStyle.UNICODE_HEAVY_BOX_WIDE, ShownBorders.ALL);
        table.addCell("ID");
        table.addCell("Title");
        table.addCell("Author");
        table.addCell("Published Year");
        table.addCell("Status");

        for (int i = startIndex; i < endIndex; i++) {
            Book b =filtered[i];
            table.addCell(String.valueOf(filtered[i].getId()));
            table.addCell(b.getTitle());
            table.addCell(b.getAuthor().getName());
            table.addCell(String.valueOf(b.getPublishedYear()));
            table.addCell(b.getStatus());
        }

        System.out.println("Page " + page);
        System.out.println(table.render());
    }

    void borrowBookById() {
        borrowMore:
        while (true){
            System.out.print("Enter Book ID: ");
            int input = sc.nextInt();
            sc.nextLine();

            boolean found = false;

            for (int i = 0; i < bookCount; i++) {
                if (books[i].getId() == input) {
                    found = true;

                    if (books[i].getStatus().equalsIgnoreCase("Unavailable")) {
                        System.out.println(ANSI_RED + "The Book ID " + input + " is Already borrow" + ANSI_RESET);
                    } else {
                        books[i].setStatus("Unavailable");
                        System.out.println(ANSI_GREEN + "Book ID " + input + " borrowed successfully!" + ANSI_RESET);

                    }
                    break;
                }
            }

            if (!found) {
                System.out.println(ANSI_RED + "Book ID not found." + ANSI_RESET);
            }

            System.out.print("Do you want to add more books? (Yes/No): ");
            String option = sc.nextLine().trim().toLowerCase();
            if (option.equalsIgnoreCase("YES") || option.equalsIgnoreCase("Y")) {
                continue borrowMore;
            } else if (option.equalsIgnoreCase("NO") || option.equalsIgnoreCase("N")) {
                break;
            }
            break;
        }
    }

    void returnBookById() {
        returnMore:
        while (true){
            System.out.print("Enter Book ID: ");
            int input = sc.nextInt();
            sc.nextLine();

            boolean found = false;

            for (int i = 0; i < bookCount; i++) {
                if (books[i].getId() == input) {
                    found = true;

                    if (books[i].getStatus().equalsIgnoreCase("Available")) {
                        System.out.println(ANSI_RED + "The Book ID " + input + "  is Already return" + ANSI_RESET);
                    } else {
                        books[i].setStatus("Available");
                        System.out.println(ANSI_GREEN + "Book ID " + input + " return successfully!" + ANSI_RESET);

                    }
                    break;
                }
            }

            if (!found) {
                System.out.println(ANSI_RED + "Book ID not found." + ANSI_RESET);
            }

            System.out.print("Do you want to add more books? (Yes/No): ");
            String option = sc.nextLine().trim().toLowerCase();
            if (option.equalsIgnoreCase("YES") || option.equalsIgnoreCase("Y")) {
                continue returnMore;
            } else if (option.equalsIgnoreCase("NO") || option.equalsIgnoreCase("N")) {
                break;
            }
            break;
        }
    }

    void deleteBookById() {
        deleteMore:
        while (true){
            System.out.print("Enter Book ID: ");
            int input = sc.nextInt();
            sc.nextLine();

            boolean found = false;

            for (int i = 0; i < bookCount; i++) {
                if (books[i].getId() == input) {
                    found = true;

                    for (int j = i; j < bookCount - 1; j++) {
                        books[j] = books[j + 1];
                    }

                    books[bookCount - 1] = null;
                    bookCount--;

                    System.out.println(ANSI_GREEN + "Book ID " + input + " deleted successfully!" + ANSI_RESET);
                    break;
                }
            }
            if (!found) {
                System.out.println(ANSI_RED + "Book ID not found." + ANSI_RESET);
            }

            System.out.print("Do you want to add more books? (Yes/No): ");
            String option = sc.nextLine().trim().toLowerCase();
            if (option.equalsIgnoreCase("YES") || option.equalsIgnoreCase("Y")) {
                continue deleteMore;
            } else if (option.equalsIgnoreCase("NO") || option.equalsIgnoreCase("N")) {
                break;
            }
            break;
        }

    }
}
