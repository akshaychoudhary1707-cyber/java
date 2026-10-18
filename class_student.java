class student{
    int rollno;
    String name;
    String branch;
    student(int rollno,String name,String branch){
        this.rollno=rollno;
        this.name=name;
        this.branch=branch;
    }


    void display(){
        System.out.println("Roll no:- "+rollno);
        System.out.println("Name:- "+name);
        System.out.println("Branch:- "+branch);
    }
}
  

public class class_student{
    public static void main(String args[]){
        student s1=new student(101,"Aditya","CSE");
        student s2=new student(102,"Kunal","ECE");
        s1.display();
        s2.display();
    }
}

