package btvn;

public class Kha1 {
    private int id;
    private String name;
    private int age;

    public Kha1() {
    }

    public Kha1(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void displayData(){
        System.out.printf("ID: %d, Name: %s, Age: %d\n", this.id, this.name, this.age);
    }

    public static void main(String[] args) {
        Kha1 student = new Kha1();
        student.displayData();
    }
}
