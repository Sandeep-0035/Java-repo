import java.util.Scanner;

public class simple_intrest {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.print("Enter the Priciple Amount:");
        double p=in.nextInt();
        System.out.print("Enter the Time:");
        int t=in.nextInt();
        System.out.print("Enter the Rate of Intrest :");
        int r=in.nextInt();
        double total=p+(p*t*r)/100;
        double intr=(p*t*r)/100;
        System.out.println("Intrest Amount:"+intr);
        System.out.println("Total Amount:"+total);
    }
    
}
