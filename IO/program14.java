import java.util.Scanner;
public class program14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter first number: ");
        int num1=sc.nextInt();
        System.out.print("enter second number: ");
        int num2=sc.nextInt();
        System.out.println(num1 + "\t" + num2);
        sc.close();
    }
}