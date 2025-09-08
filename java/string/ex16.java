public  class ex16{

public static void main(String[] args) {
    String text="patel achal";
    char[] charArray=text.toCharArray();
    

    System.out.println(text);
    System.out.println(charArray);
    for(char c: charArray){
        System.out.println(c);
    }
    System.out.println();
}

}