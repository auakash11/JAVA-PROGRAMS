import java.util.Scanner;
public class program18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter day: ");
        int day=sc.nextInt();
        System.out.print("enter month: ");
        int month=sc.nextInt();
        System.out.print("enter year: ");
        int year=sc.nextInt();
        System.out.println(day + "/" + month + "/" + year);
        sc.close();
    }
}