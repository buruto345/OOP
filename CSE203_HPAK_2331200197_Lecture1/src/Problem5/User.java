package Problem5;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int UserId;
    private String name;
    private String emailAddress;
    private List<BorrowRecord> borrowedRecords;

    public User(int userId, String name, String emailAddress) {
        UserId = userId;
        this.name = name;
        this.emailAddress = emailAddress;
        this.borrowedRecords = new ArrayList<>();
    }

    public int getUserId() {
        return UserId;
    }

    public void setUserId(int userId) {
        UserId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
    /*
     * public List<BorrowedRecord> getBookRecords() {
     * return bookRecords;
     * }
     * public void setBookRecords(List<BorrowedRecord> bookRecords) {
     * this.bookRecords = bookRecords;
     * }
     */
    // không được có getter và setter cho List fiel vì có sẽ bị add fake data;

    public void addRecord(BorrowRecord record) {
        borrowedRecords.add(record);
    }

    public void removeRecord(BorrowRecord record) {
        borrowedRecords.remove(record);
    }

    public int countOverDueDate() {
        int count = 0;
        for (BorrowRecord record : borrowedRecords) {
            if (record.isOverdue()) {
            count++;
        }
        }
        
        return count;
    }

}
