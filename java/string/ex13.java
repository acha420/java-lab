
public class ex13 {

    public static void main(String[] args) {
        String sentence = "piture to ahi baki he mere dost";
        String substring = "dost";

        boolean contains = sentence.contains(substring);
        int index = sentence.indexOf(substring);

        System.out.println(sentence);
        System.out.println(sentence.length());

        System.out.println(contains);
        System.out.println(index);
    }
}
