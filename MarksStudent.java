// Student Marks

// Create a class Student with:
// - name
// - rollNumber
// - marks1
// - marks2
// - marks3
// Create methods to calculate:
// - Total marks
// - Percentage
// - Pass or Fail

class Student{
    String name;
    int rollNumber;
    int m1,m2,m3;
    
    void TotalMarks(){
int TotalMarks = m1+m2+m3;
System.out.println("Total Number:- "+ TotalMarks);
    }
    void Percentage(){
        int TotalMarks = m1+m2+m3;
        double Percentage = (TotalMarks / 300.0)*100;
        System.out.println("Percentage: - "+Percentage);
    }
    void PassAndFail(){
        if(m1 >= 33 && m2 >= 33 && m3 >=33){
            System.out.println("Student pass");
        }else{
            System.out.println("Student Fail");
        }
    }
   
}

 public class MarksStudent{
    public static void main(String[] args){
        Student s = new Student();
        s.name = "Ram";
        s.rollNumber = 102;
        System.out.println("Student Name :- "+s.name);
        System.out.println("Student Roll no. :- "+ s.rollNumber);

        s.m1 = 69;
        s.m2 = 79;
        s.m3 =89;

        s.TotalMarks();
        s.Percentage();
        s.PassAndFail();
    }
}
