import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book Name: ");
                    String book = sc.nextLine();
                    books.add(book);
                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    System.out.println("\nBooks in Library:");
                    for (String b : books) {
                        System.out.println(b);
                    }
                    break;

                case 3:
                    System.out.print("Enter Book Name: ");
                    String search = sc.nextLine();

                    if (books.contains(search)) {
                        System.out.println("Book Found!");
                    } else {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}