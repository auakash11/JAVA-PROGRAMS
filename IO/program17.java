import java.util.Scanner;
public class program17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter first word: ");
        String word1=sc.next();
        System.out.print("enter second word: ");
        String word2=sc.next();
        System.out.println("\"" + word1 + " " + word2 + "\"");
        sc.close();
    }
}