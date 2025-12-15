import java.util.Scanner;
public class program21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your roll number: ");
        int roll=sc.nextInt();
        System.out.print("enter your name: ");
        String name=sc.next();
        System.out.println("Roll No: " + roll + ", Name: " + name);
        sc.close();
    }
}