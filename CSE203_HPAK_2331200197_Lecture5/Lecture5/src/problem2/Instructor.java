package problem2;

public class Instructor {
    private String name;
    private long id;

    public Instructor(String name, long id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        // Kiểm tra đối tượng gọi hàm với đối tượng truyền vào
        // Tránh lỗi đối tượng so sánh và đối tượng bị so sánh là 1
        if (this == obj)
            return true;

        // Kiểm tra đối tượng truyền vào có cùng loại với đối tượng cần so sánh không
        if (!(obj instanceof Instructor))
            return false;

        Instructor instructor = (Instructor) obj;
        return this.id == instructor.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public String toString() {
        return "Instructor " + name + " id " + id;
    }
}
