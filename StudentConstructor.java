class StudentConstructor{
    String name;
    int age;
    int rollNumber;
    String college;

    //Parameterized 
    StudentConstructor(String n, int a, int rollno, String c){
        name=n;
        age=a;
        rollNumber = rollno;
        college = c;

    }

public static void main(String[] args){
  StudentConstructor s1 = new StudentConstructor ("Ram",21,102,"TIT");  
  System.out.println(s1.name);
  System.out.println(s1.age);
  System.out.println(s1.rollNumber);
  System.out.println(s1.college);
}
}