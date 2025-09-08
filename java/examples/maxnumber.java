/*class maxnumbe{
    public static void main(String[] args) {
        int a=1;
        int b=2;
        int c=3;
//max number
        if(a>b && a>c){
            System.out.println("a is max");
        }
        else if(b>a && b>c){
            System.out.println("b is max");
        }
        else{
            System.out.println("c is max");
        }

        //2nd max

          if((a>b && a<c)||(a>c && a<b)) {
            System.out.println("a is 2ndmax");
        }
        else if((b>a && b<c)|| (b>c && b<a)){
            System.out.println("b is 2ndmax");
        }
        else{
            System.out.println("c is 2ndmax");
        }
    }
}*/

class MaxNumber {
    public static void main(String[] args) {
        int a = 1, b = 2, c = 3;

        // find max and min directly
        int max = Math.max(a, Math.max(b, c));
        int min = Math.min(a, Math.min(b, c));

        // middle one will be second max
        int secondMax = a + b + c - max - min;

        System.out.println("Max number = " + max);
        System.out.println("2nd Max number = " + secondMax);
    }
}
