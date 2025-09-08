
package examples;
class vihical{
    String type;
    String color;  
    
    vihical(String type, String color)
     {
        this.type = type;
        this.color = color;
    }
    void display() {
        System.out.println("Type: " + type );
        System.out.println("Color: " + color);
    }
}

public class vihicalDemo {  

    public static void main(String[] args) {
        vihical car = new vihical("Car", "red");
        vihical bike = new vihical("bike", "blue");
        vihical truck = new vihical("truck", "black");
        vihical jcb = new vihical("jcb", "yellow"); 

        
        car.display();
        bike.display();
        truck.display();
        jcb.display();
        
        
    }
}