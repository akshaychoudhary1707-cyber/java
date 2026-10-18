import java.util.LinkedList;
public class linkedlist {
    public static void main(String[] args){
        LinkedList<String> emp= new LinkedList<>();
        emp.add("Bob");
        emp.add("Aman");
        emp.add("Manya");
        emp.add("Steve");
        emp.add("Om");
        System.out.println("Does Employees contain \"Aman\"?:"+emp.contains("Aman"));
        System.out.println("Index of \"Steve\" is: "+emp.indexOf("Steve"));
        System.out.println("Last index of \"Om\" is: "+emp.lastIndexOf("Om"));
    }
}
