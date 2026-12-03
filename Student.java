// Q1. Student Details

// Create a class Student with the following properties:
// - name
// - age
// - course
// Create an object and print all student details.

class Student{
    String name;
    int age;
    String course;

    public static void main(String[] args){
        Student s1 = new Student();
            s1.name="vivek";
            s1.age =21;
            s1.course = "MCA";
        
        System.out.println(s1.name);
         System.out.println(s1.age);
          System.out.println(s1.course);

    }
}