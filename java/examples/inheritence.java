class vehicle{
    void start(){
        System.out.println("Vehicle is starting");

    }
    void stop(){
        System.out.println("Vehicle is stopping");
    }
}
    class car extends vehicle{
        void honk(){
            System.out.println("Car is honking");
        }
    }

public class inheritence {
    public static void main(String[] args) {
        car myCar = new car();
        myCar.start(); // Inherited method
        myCar.stop();  // Method from car class
        myCar.honk();  // Inherited method
    }
}