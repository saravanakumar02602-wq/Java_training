class Animals_01 {
    void Sounds() {
        System.out.println("Animal makes a sound");
    }

    static class Dog extends Animals_01 {
        @Override
        void Sounds() {
            System.out.println("Dog barks");
        }
    }

    static class Cat extends Animals_01 {
        @Override
        void Sounds() {
            System.out.println("Cat meows");
        }
    }
}

public class Test_01 {
    public static void main(String[] args) {
        Animals_01 c = new Animals_01();
        Animals_01.Dog d = new Animals_01.Dog();
        Animals_01.Cat a = new Animals_01.Cat();

        c.Sounds();
        d.Sounds();
        a.Sounds();
    }
}
