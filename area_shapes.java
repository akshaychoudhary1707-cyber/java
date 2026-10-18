import java.util.Scanner;
class area{
    float area_circle(float radius){
        return (float)(3.14*radius*radius);
    }
    float area_rectangle(float l,float w){
        return l*w;
    }
} 
public class area_shapes {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the radius of circle: ");
        float r=sc.nextFloat();
        System.out.print("Enter the length and width of the rectangle: ");
        float l=sc.nextFloat();
        float w=sc.nextFloat();
        area a = new area(); 
        float circle_area=a.area_circle(r);
        float rectangle_area=a.area_rectangle(l,w);
        System.out.println("The area of circle is "+circle_area); 
        System.out.println("The area of rectangle is "+rectangle_area);
        sc.close();
    }    
}
