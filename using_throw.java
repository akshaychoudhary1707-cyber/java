import java.util.Scanner;

public class using_throw {

    static String readMobile(Scanner sc) throws Exception {
        System.out.print("Enter Mobile number: ");
        String mobileno = sc.nextLine();

        if (mobileno.length() != 10 || !mobileno.matches("\\d{10}")) {
            throw new Exception("Invalid Mobile Number");
        }
        return mobileno;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String mobileno = readMobile(sc);
            System.out.println("Valid Mobile Number: " + mobileno);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

