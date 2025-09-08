
public class Vartype {

    int instantvar = 10;
    static int staticvar = 20;

    public void displayvariables() {

        int localvar = 30;

        System.out.println("local variable" + localvar);
        System.out.println("static  variable" + staticvar);
        System.out.println("instant variable" + instantvar);

    }

    public static void main(String[] args) {

        Vartype ex = new Vartype();
        ex.displayvariables();
    }
}
