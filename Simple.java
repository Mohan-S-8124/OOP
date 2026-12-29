import java.util.Scanner;
class Simple {
    public static void main(String args[]) 
    {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("   SIMPLE INTREST   ");
        System.out.print("Enter the  Value of P : ");
        double p = Myobj.nextDouble();
        System.out.print("Enter the  Value of T : ");
        double t = Myobj.nextDouble();
        System.out.print("Enter the  Value of R : ");
        double r = Myobj.nextDouble();
        double intrest = (p*t*r)/100.00;
        System.out.print("The Simple intrest is : " + intrest);
        Myobj.close();
        }
}