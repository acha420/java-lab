class instantV{

    private String name;
    public int age;
    protected String gread;

    public instantV(String name, int age) {
        this.name = name;
        this.age = age; 
    }

    public static void main(String[] args) {
    


        
        instantV person = new instantV("Boruto", 17);
        if(person.age > 18) {
            String message = "adult";
            System.out.println(person.name + " is " + message+"he can whatch  mikasa's hentai");
        }
        else{
            String message = "minor";
            System.out.println(person.name + " is " + message+" he can not whatch mikasa's hentai");
        }
        System.out.println("hey i am eren yeager i heard you watch mikasa's hentai😡");
    }
}