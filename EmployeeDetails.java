//Concepts: Parameterized constructor, this keyword, methods and if-else.

// Create a class EmployeeDetails with four instance variables:
// - String name
// - int id
// - double basicSalary
// - int experience
// Requirements
// 1. Create a parameterized constructor to initialize all four variables using the this keyword.
// 2. Create a calculateBonus() method to calculate and print the bonus:
//    - Experience of 5 years or more: 20% bonus.
//    - Experience of 3 years or more but less than 5 years: 10% bonus.
//    - Experience below 3 years: 5% bonus.
// 3. Create a calculateTotalSalary() method to calculate the salary including the bonus.
// 4. Create a display() method to print employee details, bonus and total salary.
// 5. Create two employee objects with different values.
class EmployeeDetails {

    String name;
    int id;
    double basicSalary;
    int experience;
    double bonus;

    EmployeeDetails(String name, int id, double basicSalary, int experience) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
        this.experience = experience;
    }

    void calculateBonus() {

        if (experience >= 5) {
            bonus = basicSalary * 20 / 100;
        } else if (experience >= 3) {
            bonus = basicSalary * 10 / 100;
        } else {
            bonus = basicSalary * 5 / 100;
        }

        System.out.println("Bonus : " + bonus);
    }

    void calculateTotalSalary() {

        double totalSalary = basicSalary + bonus;

        System.out.println("Employees total salary : " + totalSalary);
    }

    void display() {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID NO. : " + id);
        System.out.println("Employee BasicSalary : " + basicSalary);
        System.out.println("Employee experience Year : " + experience);

        calculateBonus();
        calculateTotalSalary();
    }

    public static void main(String[] args) {
        EmployeeDetails e1 = new EmployeeDetails("Ram", 102, 40000.00, 5);
        EmployeeDetails e2 = new EmployeeDetails("Ramesh", 104, 50000.00, 3);

        System.out.println("Employee 1st Details");
        e1.display();
        System.out.println("Employee 2nd Details" + "  ");
        e2.display();
    }
}
