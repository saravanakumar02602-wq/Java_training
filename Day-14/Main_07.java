interface Student {
    void study();
}

interface worker {
    void work();
}

class Person implements Student, worker {
    public void study() {
        System.out.println("Ram is Learning..");
    }

    public void work() {
        System.out.println("Ram works in company");
    }
}

public class Main_07 {
    public static void main(String[] args) {
        Person p = new Person();
        p.study();
        p.work();
    }
}
