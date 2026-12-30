import java.util.Scanner;
public class LinearSearch{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int []arr=new int [5];
        System.out.println("Enter element in array");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }   
        boolean found = false;
        System.out.println("Enter Target number:");
        int target=sc.nextInt();
        for (int j=0;j<arr.length;j++){
            if(arr[j]==target){
                found=true;
                System.out.println("Element found at index:"+j);
                break;
            }
        }
        if(found==false){
                System.out.println("Target element not found");
            }
    }
}