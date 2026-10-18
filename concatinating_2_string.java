import java.util.Scanner;
public class concatinating_2_string {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String a;
        String b;
        System.out.print("Enter the first string:- ");
        a=sc.nextLine();
        System.out.print("Enter the second string:- ");
        b=sc.nextLine();
        String c=a+b;
        System.out.print("The concatination of the two string is "+c);
        sc.close();
    }
}

