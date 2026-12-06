
// 1. Create a class PetrolPump 
// with the following instance variables:
// - String customerName
// - String vehicleNumber
// - String fuelType
// - double litres
// - double pricePerLitre
// - double totalAmount
// - double discount
// 2. Create a parameterized constructor
// Initialize customerName, vehicleNumber, fuelType and litres using the this keyword.
// 3. Create the following methods
// a) calculateFuelPrice()
// Determine the price per litre according to the selected fuel type.
// Fuel type	Price per litre
// Petrol	₹105
// Diesel	₹92
// Premium Petrol	₹115
// b) calculateTotalAmount()
// Calculate the total amount based on fuel quantity and price per litre.
// c) calculateDiscount()
// Calculate the discount according to the following conditions:
// Total amount	Discount
// ₹5,000 or above	5%
// ₹2,000 to below ₹5,000	2%
// Below ₹2,000	No discount
// d) calculateFinalBill()
// Calculate the final payable amount after deducting the discount.
// e) display()
// Display all customer details, fuel details, total amount, discount and final payable amount.
// 4. Main method
// Accept all required customer details from the user using the Scanner class
//   . Create an object using the parameterized constructor and call the display() method.
// Sample Input
// Enter Customer Name: Ram
// Enter Vehicle Number: JH02AB1234
// Enter Fuel Type: Petrol
// Enter Quantity in Litres: 25
import java.util.*;

class PetrolPump {

    String customerName;
    String vehicleNumber;
    String fuelType;
    double litres;
    double pricePerLitre;
    double totalAmount;
    double discount;
    double finalBill;

    PetrolPump(String customerName, String vehicleNumber, String fuelType, double litres) {
        this.customerName = customerName;
        this.vehicleNumber = vehicleNumber;
        this.fuelType = fuelType;
        this.litres = litres;
    }

    //calculateFuelPrice()
    void calculateFuelPrice() {
        if (fuelType.equalsIgnoreCase("petrol")) {
            pricePerLitre = 105;
        } else if (fuelType.equalsIgnoreCase("Diesel")) {
            pricePerLitre = 92;
        } else if (fuelType.equalsIgnoreCase("Premium Petrol")) {
            pricePerLitre = 115;

        }
        System.out.println("Price Per Liter " + pricePerLitre);

    }

    void calculateTotalAmount() {
        totalAmount = litres * pricePerLitre;
        System.out.println("Total Amount : " + totalAmount);
    }

    void calculateDiscount() {
        if (totalAmount >= 5000) {
            discount = totalAmount * 5 / 100;
        } else if (totalAmount >= 2000 && totalAmount <= 5000) {
            discount = totalAmount * 2 / 100;
        } else if (totalAmount <= 2000) {
            discount = 0;
        }
        System.out.println("Discount Rupees : " + discount);
    }

    void calculateFinalBill() {
        finalBill = totalAmount - discount;
        System.out.println("Final Bill : " + finalBill);
    }

    void display() {

        System.out.println("\n========== PETROL PUMP BILL ==========");

        System.out.println("customer Name : " + customerName);
        System.out.println("vehicle Number : " + vehicleNumber);
        System.out.println("fuel Type : " + fuelType);
        System.out.println("litres : " + litres);
        calculateFuelPrice();
        calculateTotalAmount();
        calculateDiscount();
        calculateFinalBill();

        System.out.println("======================================");
        System.out.println("Thank you for visiting!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Vehicle Number : ");
        String vehicle = sc.nextLine();

        System.out.println("\nSelect Fuel Type:");
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.println("3. Premium Petrol");

        System.out.print("Enter Your Choice : ");
        int choice = sc.nextInt();

        String fuleType;
        if (choice == 1) {
            fuleType = "petrol";
        } else if (choice == 2) {
            fuleType = "Diesel";
        } else if (choice == 3) {
            fuleType = "premium Petrol";
        } else {
            fuleType = "Invalid";
        }
        if (fuleType.equals("Invalid")) {
            System.out.println("Invalid Fuel Choice");
        } else {

            System.out.print("Enter Quantity in Litres : ");
            double litres = sc.nextDouble();

            if (litres > 0) {

                // Object Creation
                PetrolPump p1 = new PetrolPump(name, vehicle, fuleType, litres);
                p1.display();
            } else {
                System.out.println("Invalid Fuel Quantity");
            }

        }
    }
}
