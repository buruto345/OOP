package Problem5;

public class Pet {
    private String breed;
    private int age;
    private int weight;
    public Pet(String breed, int age, int weight) {
        this.breed = breed;
        this.age = age;
        this.weight = weight;
    }
    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
    
}
