import java.util.Scanner;
public class InputArray{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i=0;i<5;i++){
            System.out.println("Enter number in array");
            numbers[i]=sc.nextInt();
        }
        for (int j=0;j<numbers.length;j++){
            System.out.println(numbers[j]);
        }
    }
}