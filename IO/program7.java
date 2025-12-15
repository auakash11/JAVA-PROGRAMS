import java.util.Scanner;
public class program7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         System.out.print("Please enter an integer number: ");
        int number = scanner.nextInt();
        String hexLower = Integer.toHexString(number);  
        String hexUpper = Integer.toHexString(number).toUpperCase();  
        System.out.println("Hexadecimal format (lowercase): " + hexLower);
        System.out.println("Hexadecimal format (uppercase): " + hexUpper);
        scanner.close();
    }
}