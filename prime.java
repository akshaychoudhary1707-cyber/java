import java.util.Scanner;
public class prime {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n;
        int check=0;
        System.out.print("Enter a natural number:- ");
        n = sc.nextInt();
        for(int i=2;i<n;i++){
            if(n%i==0){
                check=1;
                break;
            }
            else{
                check=0;
            }
        }
        if(check==1){
            System.out.println("The given number is not a prime number");
        }
        else{
            System.out.println("The given number is a prime number");
        }
        sc.close();
    }
}

