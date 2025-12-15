import java.util.Scanner;
public class program23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your blood group: ");
        String bloodGroup=sc.next();
        System.out.println("Your blood group is: " + bloodGroup);
        sc.close();
    }
}