class examplemultipleclass {
 public void run(){
    System.out.println("vehical is running ");
 }
 public static void main(String[] args) {
    examplemultipleclass vehical = new examplemultipleclass();
    person driver = vehical.new person();
    vehical.start();
    vehical.run();
 driver.drive();

    

 }
 public void  start(){
    System.out.println("vehical is starting ");

 
    }

    class person{
        
        void drive(){
            System.err.println("person is driving the vehical");
        }
    }
}