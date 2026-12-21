package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. No-argument constructors
        System.out.println("=== 1. No-Argument Constructors ===");
        Member defaultMember = new Member();
        Book defaultBook = new Book();
        Librarian defaultLibrarian = new Librarian();

        System.out.println("Default Member: " + defaultMember.getName() + ", Age: " + defaultMember.getAge());
        System.out.println("Default Book: " + defaultBook.getInfo());
        System.out.println("Default Librarian: " + defaultLibrarian.getName() + ", Pay: $" + defaultLibrarian.calculateDailyPay());

        // 2. Parameterized constructors (including validation test)
        System.out.println("\n=== 2. Parameterized Constructors & Validation ===");
        Member badMember = new Member("Ali", -5, "00001", 10);
        System.out.println("Ali (after invalid inputs) -> Age: " + badMember.getAge() + ", Borrowed: " + badMember.getBorrowedBooks());

        Book book1 = new Book("Clean Code", "Robert Martin", 464, true);
        Librarian librarian1 = new Librarian("Amina", 8, 15.5);

        // 3. Scanner input for at least one object
        System.out.println("\n=== 3. Creating a Member from User Input ===");
        System.out.print("Enter member name: ");
        String inputName = scanner.nextLine();
        System.out.print("Enter member age: ");
        int inputAge = scanner.nextInt();
        scanner.nextLine(); // clear newline
        System.out.print("Enter ID card number: ");
        String inputId = scanner.nextLine();

        Member userMember = new Member(inputName, inputAge, inputId, 0);

        // 4. Getters and setters (before and after)
        System.out.println("\n=== 4. Getters & Setters (Before and After) ===");
        System.out.println("Before -> Name: " + userMember.getName() + ", Age: " + userMember.getAge() + ", ID: " + userMember.getIdCard());
        userMember.setName(userMember.getName() + " (Verified)");
        userMember.setAge(userMember.getAge() + 1);
        System.out.println("After  -> Name: " + userMember.getName() + ", Age: " + userMember.getAge() + ", ID: " + userMember.getIdCard());

        // 5. Demonstrating all non-static methods
        System.out.println("\n=== 5. Demonstrating Non-Static Methods ===");
        // Member methods
        System.out.println("Can " + userMember.getName() + " borrow? " + userMember.canBorrow());
        userMember.borrowBook();
        userMember.returnBook();
        userMember.returnBook(); // test returning when 0

        // Book methods
        System.out.println(book1.getInfo());
        book1.checkOut();
        System.out.println(book1.getInfo());
        book1.returnToShelf();

        // Librarian methods
        System.out.println(librarian1.getName() + "'s daily pay: $" + librarian1.calculateDailyPay());
        librarian1.giveRaise(2.5);
        System.out.println(librarian1.getName() + "'s new daily pay: $" + librarian1.calculateDailyPay());

        // 6. Array of 3 objects processed with a loop
        System.out.println("\n=== 6. Array of Books ===");
        Book[] catalog = new Book[3];
        catalog[0] = new Book("The Hobbit", "J.R.R. Tolkien", 310, true);
        catalog[1] = new Book("1984", "George Orwell", 328, false);
        catalog[2] = new Book("Dune", "Frank Herbert", 412, true);

        for (int i = 0; i < catalog.length; i++) {
            System.out.println((i + 1) + ". " + catalog[i].getInfo());
        }

        // 7. Static method accessed via the class name
        System.out.println("\n=== 7. Static Field & Method ===");
        System.out.println("Total members created: " + Member.getMemberCount());

        scanner.close();
    }
}