import java.util.Scanner;
public class program16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a character: ");
        char ch=sc.next().charAt(0);
        System.out.println("'" + ch + "'");
        sc.close();
    }
}