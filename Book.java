public class Book {
    private String title;
    private String author;
    private int yearPublished;
    private boolean isCheckedOut;
    private static int totalBooks;

    public Book(String title, String author, int yearPublished) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.isCheckedOut = false;
        Book.totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return yearPublished;
    }

    public boolean checkChecked() {
        return isCheckedOut;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public static void printFullStats() {
        System.out.printf("Total Books: %d%n", totalBooks);
    }

    public void checkout() {
        if (!this.checkChecked()) {
            this.isCheckedOut = true;
        } else {
            System.out.println("you stupid");
        }
    }

    public void returnBook() {
        if (this.checkChecked()) {
            this.isCheckedOut = false;
        } else {
            System.out.println("what's 9 + 10?");
        }
    }

    public void printInfo() {
        System.out.printf("Title: %s%n", title);
        System.out.printf("Author: %s%n", author);
        System.out.printf("Year Published: %d%n", yearPublished);
        System.out.printf("Checked Out: %b%n", isCheckedOut);
    }

    public boolean isValidYear() {
        return yearPublished > 0 && yearPublished < 2027;
    }

    public static void compareYears(Book book1, Book book2) {
        if (book1.yearPublished < book2.yearPublished) {
            System.out.println("book 1 was published first");
        } else if (book1.yearPublished > book2.yearPublished) {
            System.out.println("book 2 was published first");
        } else {
            System.out.println("dingus");
        }
    }

    public static void main(String[] args) {
        // 1. Create at least FOUR different Book objects
        Book b1 = new Book("1984", "George Orwell", 1949);
        Book b2 = new Book("The Hobbit", "J.R.R. Tolkien", 1937);
        Book b3 = new Book("stupid book for stupid people", "sage", 3005);
        Book b4 = new Book("Animal Farm", "George Orwell", 1945);

        // 2. Print the information for all four books
        System.out.println("--- BOOK INFO ---");
        b1.printInfo();
        b2.printInfo();
        b3.printInfo();
        b4.printInfo();

        // 3. Display the total number of books created
        System.out.println("--- TOTAL BOOKS ---");
        Book.printFullStats();
        System.out.println();

        // 4. Check out at least two books
        System.out.println("--- CHECKING OUT ---");
        b1.checkout();
        b2.checkout();

        // 5. Attempt to check out one of those books a second time
        b1.checkout();

        // 6. Return one of the checked-out books
        System.out.println("\n--- RETURNING ---");
        b2.returnBook();

        // 7. Display whether each book is currently available
        System.out.println("\n--- AVAILABILITY ---");
        System.out.println(b1.getTitle() + " available: " + !b1.checkChecked());
        System.out.println(b2.getTitle() + " available: " + !b2.checkChecked());
        System.out.println(b3.getTitle() + " available: " + !b3.checkChecked());
        System.out.println(b4.getTitle() + " available: " + !b4.checkChecked());

        // 8. Use isValidYear() to test at least three different years
        System.out.println("\n--- YEAR VALIDATION ---");
        System.out.println(b1.getTitle() + " (" + b1.getYear() + ") valid: " + b1.isValidYear());
        System.out.println(b2.getTitle() + " (" + b2.getYear() + ") valid: " + b2.isValidYear());
        System.out.println(b3.getTitle() + " (" + b3.getYear() + ") valid: " + b3.isValidYear());

        // 9. Use comparePublicationYears() to compare at least two pairs of books
        System.out.println("\n--- COMPARE PUBLICATION YEARS ---");
        Book.compareYears(b1, b2);
        Book.compareYears(b1, b4);

        // 10. Display the total number of books created again
        System.out.println("\n--- TOTAL BOOKS AGAIN ---");
        Book.printFullStats();
    }
}
