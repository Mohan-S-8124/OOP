import java.util.Scanner;
class VolumeRectangle {
    public static void main(String args[])
    {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter Length and Bredth and Height");
        System.out.println("Enter Length: ");
        double length =Myobj.nextDouble();
        System.out.println("Enter bredth: ");
        double bredth =Myobj.nextDouble();
        System.out.println("Enter height: ");
        double height =Myobj.nextDouble();
        double area = length * bredth * height;
         System.out.println("Area of rectangle : " + area);
        Myobj.close();
    }
}
