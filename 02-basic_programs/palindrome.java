import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the string:");
        String p=in.nextLine();
        boolean isplaindrome=true;
        int n=p.length();
        p=p.toLowerCase();
        for (int i = 0; i < n; i++) {
            if(p.charAt(i)!=p.charAt(n-i-1)){
                isplaindrome=false;
                break;
            }
        }
        if(isplaindrome)
        System.out.println("It is a palidrome");
        else
        System.out.println("It is a not a palidrome");

    }
}
