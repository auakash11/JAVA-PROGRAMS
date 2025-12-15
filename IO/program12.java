import java.util.Scanner;
public class program12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an ascii value: ");
        int ascii=sc.nextInt();
        char ch=(char) ascii;
        System.out.println("character: " + ch);
        sc.close();
    }
}