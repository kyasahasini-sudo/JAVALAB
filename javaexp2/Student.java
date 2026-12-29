package javaexp2;
class Student{
    String name;
    int id;
    String branch;
    Student(String n,int i,String b){
        name=n;
        id=i;
        branch=b;
    }
    void display(){
        System.out.println("student name:"+name);
        System.out.println("student id="+id);
        System.out.println("student branch="+branch);
        System.out.println("----------------------");
    }
    public static void main(String[] args){
        Student s1=new Student("Hasini",134,"cse");
        Student s2=new Student("Nandu",434,"DS");
        Student s3=new Student("Radha",969,"aiml");
        s1.display();
        s2.display();
        s3.display();
    }
}
