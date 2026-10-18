import java.util.Scanner;
public class traversing_array {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter the number of elements in array:- ");
        n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the elements of array:- ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("The elements in the array are:- ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
