import java.util.Scanner;
public class calculator {
    public static void main(String args[]){
        int a,b,x;
        String operator;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number:- ");
        a=sc.nextInt();
        System.out.print("\nEnter the second number:- ");
        b=sc.nextInt();
        System.out.print("Enter the operator you want to perform:- ");
        System.out.print("\n \t Type + for addition \n \t Type - for subtraction \n \t Type * for multiplication \n \t Type / for division \n \t Type % for modulus \n");
        System.out.print("Enter the operator:- ");
        operator=sc.next();
        switch(operator){
            case "+":
                x=a+b;
                System.out.println("The sum of "+a+" and "+b+" is "+x);
                break;
            case "-":
                x=a-b;
                System.out.println("The subtraction of "+a+" and "+b+" is "+x);
                break;
            case "*":
                x=a*b;
                System.out.println("The multiplication of "+a+" and "+b+" is "+x);
                break;
            case "/":
                x=a/b;
                System.out.println("The division of "+a+" and "+b+" is "+x);
                break;
            case "%":
                x=a%b;
                System.out.println("The modulus of "+a+" and "+b+" is "+x);
                break;
            default:
                System.out.println("Invalid operation");
        }
        sc.close();
    }
}
