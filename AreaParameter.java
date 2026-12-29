import java.util.Scanner;
class AreaPerameter {
    public static void main(String args[])
    {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Name : Mohan :: Roll : CSEB26136");
        System.out.println("Enter Length and Bredth ");
        System.out.println("Enter Length: ");
        double length =Myobj.nextDouble();
        System.out.println("Enter bredth: ");
        double bredth =Myobj.nextDouble();
        double area = length * bredth;
        double perimeter = 2*(length + bredth);
        System.out.println("Area of rectangle : " + area);
        System.out.println("Perimeter of the rectangle : " + perimeter);
        Myobj.close();
    }
}