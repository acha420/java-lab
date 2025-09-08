class max {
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