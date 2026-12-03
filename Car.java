// Create a class Car with:
// - brand
// - color
// - price
// Create two objects with different values and display their details.

class Car{
    String brand;
    String color;
    double price;

    public static void main(String[] arg){
        Car c1 = new Car();

        c1.brand="TATA NEXON";
        c1.color="Black";
        c1.price= 4.50000;

        System.out.println("Brand Name: "+ c1.brand);
     System.out.println("Color: "+ c1.color);
      System.out.println("Price: "+ c1.price);
    }
    

}