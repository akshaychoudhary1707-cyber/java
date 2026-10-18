import java.util.Scanner;
public class countvowels {
    public static void main(String args[]){
        String str;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string:- ");
        str = sc.nextLine();
        int count = 0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                count++;
            }
        }
        sc.close();
        System.out.print("The total number of vowels in the given string is "+count);
    }
}

