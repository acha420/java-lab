public class ex15{
    public static void main(String[] args) {
        String filename="document.pdf";

        boolean startwithdco =filename.startsWith(".pdf");
        boolean endswithpdf=filename.endsWith(".pdf");

        System.out.println(filename);
        System.out.println(startwithdco);
        System.out.println(endswithpdf);
        // cheking if filename stats with .pdf and  ends with .pdf
    }
}