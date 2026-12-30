import java.util.Scanner;
public class ArrayMinimum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []arr=new int[5];
        System.out.println("Enter number in an array");
        for (int i = 0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        for(int j=0;j<arr.length;j++){
            if(arr[j]<min){
                min=arr[j];
            }
        }
        System.out.println("Minimum:"+min);
    }
}