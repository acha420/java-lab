class forlooparrary{
    public static void main(String[] args) {
        int []arr={1,3,5,7,9,11,13,15,17,19};
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
           for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i] + " is Even");
            } else {
                System.out.println(arr[i] + " is Odd");
            }
        }

        for (int i = 0; i < arr.length; i++){
            if(arr[i]%2==0){
                evencount++;
                
                }
                else{
                    oddcount++;

                }


            }
        System.out.println("Total Even numbers: " + evencount);
        System.out.println("Total Odd numbers: " + oddcount);
        }
        

    }
