public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Java Basic", "Nguyen Van A", 120000);
        Book book2 = new Book("OOP Programming", "Tran Thi B", 150000);
        Book book3 = new Book("Data Structure", "Le Van C", 180000);

        Book[] books = {book1, book2, book3};

        for (Book book : books) {
            book.printInfo();
        }
    }
}