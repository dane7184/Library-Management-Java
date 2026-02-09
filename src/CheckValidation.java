import java.time.LocalDate;
import java.util.Scanner;
import java.util.regex.Pattern;

public class CheckValidation {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    Scanner sc = new Scanner(System.in);

    String checkTitle() {
        String input;
        String regex = "^[A-Za-z ]+$";
        Pattern pattern = Pattern.compile(regex);

        do {
            System.out.print("Enter Book title: ");
            input = sc.nextLine();

            if (!pattern.matcher(input).matches()) {
                System.out.println(ANSI_RED +
                        "Title must contain only letters and spaces." +
                        ANSI_RESET);
            }

        } while (!pattern.matcher(input).matches());

        return input;
    }

    String checkAuthorName() {
        String input;
        String regex = "^[A-Za-z ]+$";
        Pattern pattern = Pattern.compile(regex);

        do {
            System.out.print("Enter Author name: ");
            input = sc.nextLine();

            if (!pattern.matcher(input).matches()) {
                System.out.println(ANSI_RED + "Author name must contain only letters." + ANSI_RESET);
            }

        } while (!pattern.matcher(input).matches());

        return input;
    }

    String checkYearActive() {
        String input;
        int currentYear = LocalDate.now().getYear();
        String regex = "^[0-9]{4}-[0-9]{4}$";
        Pattern pattern = Pattern.compile(regex);
        while (true) {
            System.out.print("Enter Author Year Active name [1234-1224]: ");
            input = sc.nextLine();

            if (!pattern.matcher(input).matches()) {
                System.out.println(ANSI_RED + "Format must be YYYY-YYYY." + ANSI_RESET);
                continue;
            }

            String[] years = input.split("-");
            int stratYear = Integer.parseInt(years[0]);
            int endYear = Integer.parseInt(years[1]);

            if (endYear > currentYear) {
                System.out.println(ANSI_RED + "End year cannot be in the future." + ANSI_RESET);
            } else if (endYear <= stratYear) {
                System.out.println(ANSI_RED + "End year must be greater than start year." + ANSI_RESET);
            } else if (endYear - stratYear < 18) {
                System.out.println(ANSI_RED + "Author must be active at least 18 years." + ANSI_RESET);
            } else {
                return input;
            }
        }
    }

    int checkYear(int stratYear, int endYear) {
        int year;
        int currentYear = LocalDate.now().getYear();

        while (true) {
            System.out.print("Enter Book published year: ");
            year = sc.nextInt();
            sc.nextLine();

            if (year < 0) {
                System.out.println(ANSI_RED + "Year cannot be negative." + ANSI_RESET);
            } else if (year > currentYear) {
                System.out.println(ANSI_RED + "Book cannot be published in the future." + ANSI_RESET);
            } else if (year < stratYear || year > endYear) {
                System.out.println(ANSI_RED + "Book year must be between " + stratYear + " and " + endYear + "." + ANSI_RESET);
            } else if (year - stratYear < 18) {
                System.out.println(ANSI_RED + "Author must be active at least 18 years." + ANSI_RESET);
            } else {
                return year;
            }
        }
    }
}
