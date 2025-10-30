import java.util.Scanner;
public class Mulitiplication_table {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=in.nextInt();
        for (int i = 1; i < 11; i++) {
            int res=num*i;
            System.out.println(num+" x "+i+" = "+res );
        }
    }
}
