// Mobile Details

// Create a class Mobile with:
// - brand
// - model
// - price
// - ram
// Create three objects and display their information.

class Mobile{
    String brand;
    String model;
    int price;
    int ram;
}

class MobileDetails{
    public static void main(String[] args){
        Mobile m = new Mobile();
        m.brand = "Sumsung";
        m.model = "S24";
        m.price = 45999;
        m.ram = 8;

        System.out.println("Brand Name :- "+m.brand);
        System.out.println("Model Name :- "+m.model);
        System.out.println("Price :- "+m.price);
        System.out.println("Ram :- "+m.ram);
    }
}