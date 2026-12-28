class Animals {
    void display() {
        System.out.println("Animal can eat foods.");
    }
}

class Cat extends Animals {
    void special() {
        System.out.println("Cats can rotate their ears up to 180 degrees.");
    }
}

class GermanyCat extends Cat {
    void gSpecial() {
        System.out.println("German cats are special in appearance and very attractive.");
    }
}

public class Main_02 {
    public static void main(String[] args) {
        GermanyCat gc = new GermanyCat();
        gc.display();   
        gc.special();   
        gc.gSpecial();  
    }
}
