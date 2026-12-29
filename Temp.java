import java.util.Scanner;
public class Temp {
    public static void main(String[] args) 
    {
        Scanner Myobj = new Scanner(System.in);
        System.out.print("Enter the Temperature in Celsius : ");
        double celsius = Myobj.nextDouble();
        double Farenheit = (celsius * 9/5 ) + 32;
        System.out.print("Temperature in Farenheit : " + Farenheit);
        Myobj.close();
    }
}