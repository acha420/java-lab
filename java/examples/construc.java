public class construc{
String name;
String collagename;
int rollnumber;


construc(String a,String b,int c)
{
this.name=a;
this.collagename=b;
this.rollnumber=c;

System.out.println(a+" "+b+" "+c);

}
public static void main(String[] args)
{
construc c=new construc("achal","PARUL UNIVERSITY",24);
}
}