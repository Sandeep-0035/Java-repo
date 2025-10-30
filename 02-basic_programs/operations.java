import java.util.Scanner;

public class operations {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Enter the number1:");
        int num1=in.nextInt();
        System.out.print("Enter the number2:");
        int num2=in.nextInt();
        System.out.println("Enter the operators(+,-,*,/):");
        char op=in.next().trim().charAt(0);
        if(op=='+')
        System.out.println("The sum is "+ (num1+num2));
        else if(op=='-')
        System.out.println("The difference is "+ (num1-num2));
        else if(op=='*')
        System.out.println("The product is  "+ (num1*num2));
        else if(op=='*'){
            if(num2==0)
            System.out.println("not defined");
            else
            System.out.println("The product is  "+ (num1*num2));
        }
        else{
            System.out.println("Enter the valid operator");
        }
    }
    
}
