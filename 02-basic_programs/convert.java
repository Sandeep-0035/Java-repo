import java.util.Scanner;

public class convert{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.print("Enter the Amount in Rupees:");
        double rup=in.nextDouble();
        double usd=rup/83.20;
        System.out.println("The Amount in USD:"+usd);
    }
}