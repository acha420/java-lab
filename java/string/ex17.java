
import java.util.Arrays;



public class ex17{

    public static void main(String[] args) {
        String data="apple,banana,orange";
        String[] fruits=data.split(",");

        System.out.println(data);
        System.out.println(Arrays.toString(fruits));

        for(String fruit:fruits){
            System.out.println(fruit);
        }
    }

}