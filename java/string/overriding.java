class animal {
    void eat() {
        System.out.println("animal is eating");
    }
}   

class dog extends animal {
    void eat() {
        System.out.println("dog is eating");
    }
}
public class overriding {
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        animal a = new animal();
        a.eat();
    }

}