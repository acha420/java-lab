class ex19{
    public static void main(String[] args) {
        String text="racecar";
        boolean ispalindrome= checkPalindrome (text);

        System.out.println(""+text+"  is palindrome  "+ispalindrome);

    }
    public static boolean  main(String str ) 
    
    {
        int left=0;
        int right=str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;

            }
            left++;
            right --;
            
        }
        return true;        
    }

    private static boolean checkPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }   
}