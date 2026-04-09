package Problem9;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // Tạo thư viện
        LibrarySystem library = new LibrarySystem();

        // Thêm sách
        Book book1 = new Book("978-0134685991", "Effective Java");
        Book book2 = new Book("978-0596009205", "Head First Design Patterns");
        Book book3 = new Book("978-0201633610", "Design Patterns");
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        System.out.println("BOOK LIST");
        library.showBookList();
        System.out.println("\n" + "=".repeat(50));

        // Thêm user
        User user1 = new User("U001", "Nguyen Van A", "vana@email.com");
        User user2 = new User("U002", "Tran Thi B", "thib@email.com");
        
        library.addUser(user1);
        library.addUser(user2);
        System.out.println("USER LIST");
        library.showUserList();
        
        // User1 mượn sách (thành công)
        library.borrowBook(user1,book1, LocalDate.of(2026, 1, 30));
        
        // User2 cố mượn sách đã được mượn (thất bại)
        library.borrowBook(user2,book1, LocalDate.of(2026, 2, 3));
        
        // Tạo các bản ghi quá hạn cho user1 (để test rule "more than 1 overdue")
        LocalDate pastDate1 = LocalDate.now().minusDays(11);
        LocalDate pastDate2 = LocalDate.now().minusDays(10);
        BorrowingRecord record1 = new BorrowingRecord(user1, book2, pastDate1);
        BorrowingRecord record2 = new BorrowingRecord(user1, book3, pastDate2);
        library.addBorrowingRecord(record1);
        library.addBorrowingRecord(record2);
        System.out.println("=".repeat(50));
        
        // User1 cố mượn sách khác nhưng có quá nhiều sách quá hạn
        Book book4 = new Book("978-1234567890", "Clean Code");
        library.addBook(book4);
        library.borrowBook(user1, book4, LocalDate.of(2026, 1, 7));

        // Hiển thị tất cả bản ghi
        library.showBorrowingRecord();
    }
}