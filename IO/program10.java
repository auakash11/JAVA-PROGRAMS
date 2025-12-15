import java.util.Scanner;

public class program10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter an octal number: ");
        String oct=sc.next();
        try {
            int number=Integer.parseInt(oct, 8);
            System.out.print("integer value: " + number);
        } catch (NumberFormatException e) {
            System.out.print("invalid octal number");
        }
        
        sc.close();
    }
}