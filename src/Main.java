import java.util.Scanner;

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_YELLOW = "\u001B[33m";

    public static void main(String[] args) {
        Library library = new Library();
        library.createLibrary();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
            System.out.println("========================= Library Management System =========================");
            System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
            System.out.println("1. Add Book");
            System.out.println("2. Show All Book");
            System.out.println("3. Show Available Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit\n\n");
            System.out.print("Choose your option: ");

            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("============================== Add Book System ==============================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.addBook();
                    break;
                case 2:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("============================== Show All System ==============================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.showAllBooks();
                    int option;
                    do{
                        System.out.print("\n1. Show First Page\t");
                        System.out.print("2. Show Last Page\t");
                        System.out.println("3. Exit");
                        System.out.print("\nPlease enter ur option: ");
                        option = sc.nextInt();
                        switch (option) {
                            case 1:
                                System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                                System.out.println("========================= Show First Page =========================");
                                System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                                library.showAllBooks();
                                break;
                            case 2:
                                System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                                System.out.println("============================== Show Last Page ===============================");
                                System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                                library.showLastBook();
                                break;
                        }
                        continue;
                    } while (option != 3);

                    break;
                case 3:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("========================= Show Book Status Available =========================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.showBookByStatus("Available");
                    break;
                case 4:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("============================ Borrow Book System =============================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.borrowBookById();
                    break;
                case 5:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("============================ Return Book System  ============================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.returnBookById();
                    break;
                case 6:
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    System.out.println("=========================== Delete Book ID System ==========================");
                    System.out.println(ANSI_YELLOW + "=============================================================================" + ANSI_RESET);
                    library.deleteBookById();
                    break;
                case 7:
                    break;
            }
        } while (choice != 8);
    }
}