package Problem9;

import java.time.LocalDate;

public class BorrowingRecord {
    private User borrowingUser;
    private Book borrowingBook;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private BorrowingStatus status;
    public BorrowingRecord(User borrowingUser, Book borrowingBook, LocalDate dueDate) {
        this.borrowingUser = borrowingUser;
        this.borrowingBook = borrowingBook;
        this.borrowDate = LocalDate.now();
        this.dueDate = dueDate;
        this.status = BorrowingStatus.BORROWING;
    }
    public User getBorrowingUser() {
        return borrowingUser;
    }
    public void setBorrowingUser(User borrowingUser) {
        this.borrowingUser = borrowingUser;
    }
    public Book getBorrowingBook() {
        return borrowingBook;
    }
    public void setBorrowingBook(Book borrowingBook) {
        this.borrowingBook = borrowingBook;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public BorrowingStatus getStatus() {
        return status;
    }
    public void setStatus(BorrowingStatus status) {
        this.status = status;
    }
    public boolean isOverDue () {
        return LocalDate.now().isAfter(dueDate);
    }
    
    @Override
    public String toString() {
        return "BorrowingRecord : User: " + borrowingUser + " Book " + borrowingBook + " borrowDate "
                + borrowDate + ", dueDate " + dueDate + " status " + status +"\n";
    }
    public void updateStatus () {      // Hàm để cập nhật trạng tráng của book
        if (this.status == BorrowingStatus.BORROWING) {
            return;
        } else if (isOverDue()) {
            this.status = BorrowingStatus.OVERDUE;
        } else {
            this.status = BorrowingStatus.RETURNED;
        }
    }
    
    
}
