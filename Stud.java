import java.util.Scanner;
class Stud {
    public static void main(String[] args) {
        Scanner det = new Scanner(System.in);
        
        System.out.print("Enter Student Name :");
        String name = det.next();
        System.out.print("Enter the Roll no. :");
        String roll = det.next();
        System.out.print("Enter the mobile number :");
        long number = det.nextLong();
        System.out.println("-------STUDNET DETAILS-------");
        System.out.println("Student Name : " + name);
        System.out.println("Student Roll number : " + roll);
        System.out.println("Student Mobile number : " + number);
        det.close();
        
    }
}