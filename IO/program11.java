import java.util.Scanner;
public class program11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = (int) ch;
        System.out.println("ascii value: " + ascii);
        sc.close();
    }
}