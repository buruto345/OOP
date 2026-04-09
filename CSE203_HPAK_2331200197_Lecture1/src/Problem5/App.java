package Problem5;
import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Book book = new Book("ABC", "Conan", 5);
        book.setBorrow();
        System.out.println("ISBN: "+ book.getISBN()+" title: "+book.getTitle()+" number day: "+ book.getNumberDay()+ " bookStatus " + book.isAvailable());
        User user = new User(123, "Kiet", "kiet@.com");
        System.out.println("UserID: "+ user.getUserId()+" name: "+user.getName()+" email Address:  " + user.getEmailAddress());
        BorrowRecord record1 = new BorrowRecord(user, book, LocalDate.parse("2026-01-14"), LocalDate.parse("2026-01-19"));
        user.addRecord(record1);
    }
}