import java.util.Scanner;
public class GreaterNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        System.out.println("Enter a number");
        int num1 = sc.nextInt();
        if(num>num1){
            System.out.println("num is greater");
        }
        else if(num1>num){
            System.out.println("num1 is greater");
        }
        else{
            System.out.println("Number is equal");
        }

    }
}
