import java.util.Scanner;
class AreaTriangle {
    public static void main(String args[])
    {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter Base and Height ");
        System.out.println("Enter Base: ");
        double base =Myobj.nextDouble();
        System.out.println("Enter height: ");
        double height =Myobj.nextDouble();
        double area = 0.5*(base * height);
        System.out.println("Area of rectangle : " + area);
        Myobj.close();
    }
}
