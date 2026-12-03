// Create a class Circle with a variable radius.

// Create two methods:
// - calculateArea()
// - calculateCircumference()

class CircleArea{
   double radius = 5.0;

    // Method to calculate Area

    void calculateArea(){
        double area = 3.14*radius*radius;
        System.out.println("Area of Circle:"+ area);
    }
     // Method to calculate Circumference

     void calculateCircumference(){
        double circumferrence = 2*3.14*radius;
        System.out.println("Circumferrence :"+ circumferrence );

     }
     public static void main(String[] args){
        CircleArea c1 = new CircleArea();
         c1.calculateArea();
        c1.calculateCircumference();
     }


}