import java.util.Scanner;
class Grade {
    public static void main(String[] args)
    {
        Scanner Mark = new Scanner(System.in);
        System.out.print("Enter the Student Roll number : ");
        String roll = Mark.next();
        System.out.print("Enter the Subject 1 mark : ");
        int m1 = Mark.nextInt();
        System.out.print("Enter the Subject 2 mark : ");
        int m2 = Mark.nextInt();
        System.out.print("Enter the Subject 3 mark : ");
        int m3 = Mark.nextInt();
        System.out.print("Enter the Subject 4 mark : ");
        int m4 = Mark.nextInt();
        System.out.print("Enter the Subject 5 mark : ");
        int m5 = Mark.nextInt();
        System.out.print("Enter the Subject 6 mark : ");
        int m6 = Mark.nextInt();
        long total = m1+m2+m3+m4+m5+m6;
        float percentage = total/6 ;
        System.out.println("-----STUDENT 1 DETAILS-----");
        System.out.println("Roll Number : " + roll);
        System.out.println("Total Marks : " + total);
        System.out.println("Percentage : " + percentage + " % ");
        System.out.println("---------------------------------");

        System.out.print("Enter the Student Roll number : ");
        String Roll = Mark.next();
        System.out.print("Enter the Subject 1 mark : ");
        int n1 = Mark.nextInt();
        System.out.print("Enter the Subject 2 mark : ");
        int n2 = Mark.nextInt();
        System.out.print("Enter the Subject 3 mark : ");
        int n3 = Mark.nextInt();
        System.out.print("Enter the Subject 4 mark : ");
        int n4 = Mark.nextInt();
        System.out.print("Enter the Subject 5 mark : ");
        int n5 = Mark.nextInt();
        System.out.print("Enter the Subject 6 mark : ");
        int n6 = Mark.nextInt();
        long Total = n1+n2+n3+n4+n5+n6;
        float Percentage = total/6 ;
        System.out.println("-----STUDENT 1 DETAILS-----");
        System.out.println("Roll Number : " + Roll);
        System.out.println("Total Marks : " + Total);
        System.out.println("Percentage : " + Percentage + " % ");
        System.out.println("---------------------------------");
        
        System.out.print("Enter the Student Roll number : ");
        String r = Mark.next();
        System.out.print("Enter the Subject 1 mark : ");
        int a1 = Mark.nextInt();
        System.out.print("Enter the Subject 2 mark : ");
        int a2 = Mark.nextInt();
        System.out.print("Enter the Subject 3 mark : ");
        int a3 = Mark.nextInt();
        System.out.print("Enter the Subject 4 mark : ");
        int a4 = Mark.nextInt();
        System.out.print("Enter the Subject 5 mark : ");
        int a5 = Mark.nextInt();
        System.out.print("Enter the Subject 6 mark : ");
        int a6 = Mark.nextInt();
        long t = a1+a2+a3+a4+a5+a6;
        float p = total/6 ;
        System.out.println("-----STUDENT 1 DETAILS-----");
        System.out.println("Roll Number : " + r);
        System.out.println("Total Marks : " + t);
        System.out.println("Percentage : " + p + " % ");
        System.out.println("---------------------------------");
        Mark.close();
    }
}
