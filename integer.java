import java.util.Scanner;
public class integer {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter and number:- ");
        int a;
        a = sc.nextInt();
        if(a<0){
            System.out.print("The entered number is negative");
        }
        else if(a>0){
            System.out.print("The entered number is positive");
        }
        else{
            System.out.print("The number is 0");
        }
        sc.close();
    }
}
