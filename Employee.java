// Create a class Employee with three variables:
// - name
// - id
// - salary
// Create a parameterized constructor to initialize these variables and a display()
//  method to print employee details. Create two employee objects with different values.

class Employee{
    String name;
    int age;
    int salary;

    Employee(String name, int age, int salary){
        this.name=name;
        this.age=age;
        this.salary=salary;
    }
    void display(){
    System.out.println("name :- "+ name);
    System.out.println("age :- "+ age);
    System.out.println("salary :- "+ salary);

    }
    public static void main(String[]args){
       
        Employee e1 = new Employee("Ram",21,60000);
       
        Employee e2 = new Employee("Ramesh",24,90000);
        
         System.out.println("Employee one Details : ");
       e1.display();
        System.out.println("Employee Second Details : ");
       e2.display();
    }
}