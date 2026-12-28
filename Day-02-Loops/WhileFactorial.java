import java.util.Scanner;
public class WhileFactorial{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int i=1;
        int p=1;
        while(i<=n){
            p=p*i;
            
            i++;
        }
        System.out.println(p);
    }
}