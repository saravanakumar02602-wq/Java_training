class constructor_03 { 
    String name = "ABC"; 
    
    void display() { 
        System.out.println(name); 
    } 

    void show(constructor_03 s) {
        s.display(); 
    }
    
    void callDisplay() { 
        // Passing current object
        show(this); 
    } 
} 

public class samp{ 
    public static void main(String[] args) { 
        constructor_03 c1 = new constructor_03(); 
        c1.callDisplay(); 
    } 
}
