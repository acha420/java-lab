class grandparant{
    void grandparant(){
        System.out.println("we are planting");
    }   
}
class parent extends grandparant{
    void parent(){
        System.out.println("we are outing");
    }
}
public class child extends parent{
    public static void main(String[] args) {
        child c=new child();
        c.grandparant();
        c.parent();
        System.out.println("we are playing");
    }
}