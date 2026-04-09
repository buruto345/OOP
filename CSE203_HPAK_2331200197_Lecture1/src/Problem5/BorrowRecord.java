package Problem5;

import java.time.LocalDate;

public class BorrowRecord {
    private User user;
    private Book book;
    private LocalDate date;
    private LocalDate dueDate;

    public BorrowRecord(User user, Book book, LocalDate date, LocalDate dueDate) {
        this.user = user;
        this.book = book;
        this.date = date;
        this.dueDate = dueDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isOverdue() {
        LocalDate today = LocalDate.now();
        if (today.isAfter(this.dueDate)) {
            return true; // true nếu now sau dueDate => trễ
        } else {
            return false; // fale nếu now trước dueDate => sớm
        }
    }

}
