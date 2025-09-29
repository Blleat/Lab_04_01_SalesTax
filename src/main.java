import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int price = 0;
        double tax = 0;

        System.out.print("Input price of your purchase: ");
        price = in.nextInt();

        tax = price * 0.05;
        System.out.println("Your sales tax is $" + tax);


    }
}