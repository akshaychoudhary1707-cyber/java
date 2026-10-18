import java.util.Scanner;
public class switch_case {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        int x;
        System.out.print("Enter a number from 1 to 5: ");
        x = sc.nextInt();
        switch(x){
            case 1 -> System.out.println("20 X 1 = 20");
            case 2 -> System.out.println("20 X 2 = 40");
            case 3 -> System.out.println("20 X 3 = 60");
            case 4 -> System.out.println("20 X 4 = 80");
            case 5 -> System.out.println("20 X 5 = 100");
            default -> System.out.println("Default case");
        }
        sc.close();
    }
}


