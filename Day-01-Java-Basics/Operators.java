import java.util.Scanner;
public class Operators{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int a = sc.nextInt();
        System.out.println("Enter another number");
        int b = sc.nextInt();
        int sum=0;
        sum=a+b;
        int mul=a*b;
        int mod=a%b;
        int div=a/b;
        System.out.println("Sum = "+a+"\nMultiplication = "+mul+"\nModulus = "+mod+"\nDivide = "+div);
    }
}