public class inheritence {
  static class Person{
    String name;
    int age;
    String gender;
    public Person(String name,int age,String gender){
      this.name=name;
      this.age=age;
      this.gender=gender;
    }
  }
  static class Student extends Person{
    int StudentId;
    String collegeName;
    public Student(String name,int age,String gender,int StudentId,String collegeName){
      super(name, age, gender);
      this.StudentId=StudentId;
      this.collegeName=collegeName;
    }
    void display(){
      System.out.println("Name :"+ name);
      System.out.println("Age :"+ age);
      System.out.println("Gender :"+ gender);
      System.out.println("Student Id :"+ StudentId);
      System.out.println("College :"+ collegeName);
    }
  }
  
  public static void main(String[] args) {
    Student st=new Student("Akshay Choudhary", 19,"Male",258,"ABES");
    st.display();
  }
}