import java.util.Scanner;
public class discount {
    public static void main(String args[]){
        int price;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the price of the product:- ");
        price = sc.nextInt();
        String coupon;
        System.out.print("Do you have a coupon? (yes/no):- ");
        sc.nextLine();
        coupon = sc.nextLine();
        if(coupon.equals("yes") || coupon.equals("YES") || coupon.equals("Yes")){
            System.out.print("Enter the discount percentage on coupon:- ");
            int discount = sc.nextInt();
            price = price - ((discount*price)/100);
        }
        sc.close();
        System.out.print("The amount you have to pay is "+price);  
    }
}

