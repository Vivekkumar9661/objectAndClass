// Create a class Rectangle with two instance variables:
// - length
// - width
// Requirements
// 1. Create a parameterized constructor to initialize length and width.
// 2. Create a method calculateArea() to calculate and print the area.
// 3. Create a method calculatePerimeter() to calculate and print the perimeter.
// 4. Create a method display() to print the length and width.
// 5. Create two objects with different values inside the main() method.
// Formula
// - Area = length × width
// - Perimeter = 2 × (length + width)


class Rectangle{
    double length,width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    void calculateArea(){
        double area = length*width;
        System.out.println("Area of Rectangle "+ area);
    }
     void calculatePerimeter(){
        double perimeter = 2*(length + width);
        System.out.println("Area of Rectangle "+ perimeter);
        
    }
    // Display Method
        void display(){
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        calculateArea();
        calculatePerimeter();
     }
     public static void main(String[] args){
        Rectangle r1 = new Rectangle (2.5, 5);
        Rectangle r2 = new Rectangle (9,5);

         System.out.println("Rectangle 1:");
        r1.display();

        System.out.println("Rectangle 2:");
        r2.display();
     }
    
}