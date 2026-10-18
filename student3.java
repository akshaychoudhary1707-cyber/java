public class student3 {
    int id;
    String name;
    static String college="ABES Engineering College";
    student3(int i,String n){
        id = i;
        name = n;
    }
    void display(){
        System.out.println(id+" "+name+" "+college);
    }
    public static void main(String args[]){
        student3 s1=new student3(111,"Karan");
        student3 s2=new student3(222,"Aryan");
        s1.display();
        s2.display();
    }
}
