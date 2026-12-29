import java.util.Scanner;
public class ArraySum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[]= new int[5];
        for (int i =0;i<5;i++){
            System.out.println("Enter number in array");
            num[i]=sc.nextInt();
        }
        int sum=0;
        for(int j=0;j<num.length;j++){
            sum+=num[j];
        }
        System.out.println(sum);
    }

}