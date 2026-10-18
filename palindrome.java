import java.util.Scanner;
public class palindrome {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:- ");
        int num=sc.nextInt();
        int originalnumber=num;
        int reverse=0;
        while(num!=0){
            int digit=num%10;
            reverse=reverse*10+digit;
            num=num/10;
        }
        if(originalnumber==reverse){
            System.out.print("The number is palindrome");
        }
        else{
            System.out.print("The number is not palindrome");
        }
        sc.close();
    }
    
}
