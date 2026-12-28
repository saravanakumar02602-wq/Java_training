public class constructor_02 {
    String name;
    int age;

    constructor_02(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {
        constructor_02 s1 = new constructor_02("abc", 20);
        s1.display();
    }
}
