import java.util.Scanner;

public class exception_handling {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            
            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            
            int result = a / b;   // May cause ArithmeticException
            
            int arr[] = {1, 2, 3};
            System.out.println("Array element: " + arr[5]); // May cause ArrayIndexOutOfBoundsException
            
            System.out.println("Result: " + result);
        }
        
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        }
        
        catch (Exception e) {
            System.out.println("General Exception occurred: " + e);
        }
        
        finally {
            System.out.println("Finally block executed.");
            sc.close();
        }
    }
}