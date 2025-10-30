import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=in.nextInt();
        int copy =num;
        double d=Math.floor(Math.log10(Math.abs(num)))+1;
        double res=0;
        while(num >0){
            double digi= num%10;
            res = res+Math.pow(digi,d);
            num = num/10;
        }
        if(copy==res)
        System.out.println(res+" is a Armstrong number");
        else
        System.out.println(res+" is a not Armstrong number");
        
    }
}
