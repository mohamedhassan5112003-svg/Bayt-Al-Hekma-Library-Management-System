import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== BAYT AL HEKMA LIBRARY =====");
            System.out.println("1. Add Item");
            System.out.println("2. Register Member");
            System.out.println("3. Display Items");
            System.out.println("4. Display Members");
            System.out.println("5. Borrow Item");
            System.out.println("6. Return Item");
            System.out.println("0. Exit");
            System.out.println("================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    library.displayItems();
                    break;

                case 4:
                    library.displayMembers();
                    break;

                case 5:
                    borrowItem();
                    break;

                case 6:
                    returnItem();
                    break;

                case 0:
                    System.out.println("Thank you for using Bayt Al Hekma Library!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        input.close();
    }

    public static void addItem() {

        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt("Choose item type: ");

        int id = readInt("Enter item ID: ");
        String title = readText("Enter title: ");

        try {
            LibraryItem item;

            switch (type) {

                case 1:
                    String author = readText("Enter author: ");
                    item = new Book(id, title, author);
                    break;

                case 2:
                    int issue = readInt("Enter issue number: ");
                    item = new Magazine(id, title, issue);
                    break;

                case 3:
                    int duration = readInt("Enter duration: ");
                    item = new DVD(id, title, duration);
                    break;

                default:
                    System.out.println("Invalid item type.");
                    return;
            }

            if (library.addItem(item))
                System.out.println("Item added successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void registerMember() {

        System.out.println("1. Student");
        System.out.println("2. Teacher");

        int type = readInt("Choose member type: ");

        int id = readInt("Enter member ID: ");
        String name = readText("Enter member name: ");

        try {
            Member member;

            switch (type) {

                case 1:
                    int grade = readInt("Enter grade: ");
                    member = new Student(id, name, grade);
                    break;

                case 2:
                    String department = readText("Enter department: ");
                    member = new Teacher(id, name, department);
                    break;

                default:
                    System.out.println("Invalid member type.");
                    return;
            }

            if (library.registerMember(member))
                System.out.println("Member registered successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void borrowItem() {

        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");

        if (library.borrowItem(memberId, itemId))
            System.out.println("Item borrowed successfully.");
    }

    public static void returnItem() {

        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        int daysLate = readInt("Enter late days: ");

        double fee = library.returnItem(memberId, itemId, daysLate);

        if (fee >= 0) {
            System.out.printf("Return successful! Late fee: EGP %.2f%n", fee);
        }
    }

    public static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static String readText(String message) {

        while (true) {
            System.out.print(message);

            String text = input.nextLine().trim();

            if (!text.isEmpty())
                return text;

            System.out.println("This field cannot be empty.");
        }
    }
}