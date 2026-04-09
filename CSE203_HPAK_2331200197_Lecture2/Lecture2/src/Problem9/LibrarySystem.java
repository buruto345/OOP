package Problem9;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LibrarySystem {
    private List<Book> books;
    private List<User> users;
    private List<BorrowingRecord> borrowingRecords;
    public LibrarySystem() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.borrowingRecords = new ArrayList<>();
    }
    public List<Book> getBooks() {
        return books;
    }
    public List<User> getUsers() {
        return users;
    }
    public List<BorrowingRecord> getBorrowingRecords() {
        return borrowingRecords;
    }
    public boolean verifyUser(User targetUser) {
        for (User user : users) {
            if (user.equals(targetUser)) {
                return true;
            }
        }
        return false;
    }
    public void addUser(User targetUser) {
        this.users.add(targetUser);
    }    
    public void removeUser(User targetUser) {
        this.users.remove(targetUser);
    }
    public boolean verifyBook(Book targetBook) {
        for (Book book : books) {
            if (book.equals(targetBook)) {
                return true;
            }
        }
        return false;
    } 
    public void addBook(Book targetBook) {
        this.books.add(targetBook);
    }    
    public void removeBook(User targetBook) {
        this.users.remove(targetBook);
    }
    public void showBookList() {
        for (Book book : books) {
            System.out.println(book);
        }
    }
    public void showUserList() {
        for (User user : users) {
            System.out.println(user);
        }
    }
    public void showBorrowingRecord () {
        for (int i = 0; i < borrowingRecords.size(); i++) {
            System.out.println(i+" "+ borrowingRecords.get(i));
        }
    }
    public void addBorrowingRecord(BorrowingRecord record) {
        borrowingRecords.add(record);
    }
    public boolean checkOverDue (User user) {
        int count = 0;
        for (BorrowingRecord record : borrowingRecords) {
            if (record.getBorrowingUser().equals(user)) {
                record.updateStatus();  // cập nhật trạng thái của sách theo thời gian thực
                if (record.getStatus()==BorrowingStatus.OVERDUE) {
                    count++;
                }
            }
        }
        return count>1;
    }
    public boolean isBookAvailable (Book targetBook) {
        if (!verifyBook(targetBook)) {
            return false;
        }
        for (BorrowingRecord record : borrowingRecords) {
            if (record.getBorrowingBook().equals(targetBook) 
                && record.getStatus() == BorrowingStatus.BORROWING) {
                return false;
            }
        }
        return true;
    }
    
    public void borrowBook (User targetUser, Book targetBook, LocalDate dueDate) {
        // Kiểm tra sách có sẳn để mượn không
        if (!isBookAvailable(targetBook)) {
            return ;
        }
        // Kiểm tra user có phải là sinh viên trường không
        if (!verifyUser(targetUser)) {
            return ;
        }
        // Kiểm tra user có giữ sách quá hạn không
        if (checkOverDue(targetUser)) {
            return ;
        }
        // Mượn thành công thì thêm vào record
        BorrowingRecord record = new BorrowingRecord(targetUser, targetBook, dueDate); // Tạo một đối tượng record mới
        addBorrowingRecord(record);
    }
}
