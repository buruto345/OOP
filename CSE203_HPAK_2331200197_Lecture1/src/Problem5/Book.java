package Problem5;

public class Book {
    private String ISBN;
    private String title;
    private int numberDay;
    private BookStatus status;
    public Book(String iSBN, String title, int numberDay) {
        ISBN = iSBN;
        this.title = title;
        this.numberDay = numberDay;
        this.status = status.AVAILABLE; // sách ban đầu chưa được mượn
    }
    public String getISBN() {
        return ISBN;
    }
    public void setISBN(String iSBN) {
        ISBN = iSBN;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getNumberDay() {
        return numberDay;
    }
    public void setNumberDay(int numberDay) {
        this.numberDay = numberDay;
    }
    public boolean isAvailable() {
        return this.status == status.AVAILABLE; // kiểm tra xem sách đã được mượn chưa
    }
    public void setBorrow() {
        this.status = status.BORROW; // sau khi cho mượn set lại status của sách
    }
    public void setAvailable() {
        this.status = status.AVAILABLE; // khi trả sách lại cho thư viên set lại trang thái available
    } 
}
