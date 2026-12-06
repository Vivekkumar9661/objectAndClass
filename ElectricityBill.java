// Create a class ElectricityBill 

// with the following instance variables:
// - String customerName
// - int customerId
// - int unitsConsumed
// - double billAmount
// - double surcharge
// Requirements
// 1. Create a parameterized constructor to initialize customerName, customerId and unitsConsumed using the this keyword.
// 2. Create a calculateBill() method using the following conditions:
// Units consumed	Rate per unit
// Up to 100 units	₹5
// 101 to 200 units	₹7
// Above 200 units	₹10
// Apply the selected rate to all consumed units.
// 3. Create a calculateSurcharge() method:
//    - If the bill amount is greater than ₹2,000, apply a 10% surcharge.
//    - Otherwise, no surcharge.
// 4. Create a calculateFinalBill() method.
// 5. Create a display() method to print all customer details and calculations.
// 6. Create two objects with different values.
class ElectricityBill {

    String customerName;
    int customerId;
    int unitConsumed;
    double billAmount;
    double surCharge;
    //double rate;
    double finalBillAmount;

    // PARAMETERIZED CONSTRUCTOR
    ElectricityBill(String customerName, int customerId, int unitConsumed) {
        this.customerName = customerName;
        this.customerId = customerId;
        this.unitConsumed = unitConsumed;
    }

    // CALCULATE BILL
    void customerName() {
        if (unitConsumed <= 100) {
            billAmount = unitConsumed * 5;
        } else if (unitConsumed >= 101 && unitConsumed <= 200) {
            billAmount = unitConsumed * 7;
        } else {
            billAmount = unitConsumed * 10;
        }

        System.out.println("Bill Amount :- " + billAmount);
    }

    // CALCULATE SURCHARGE
    void calculateSurcharge() {

        if (billAmount >= 2000) {
            surCharge = billAmount * 10 / 100;
        } else {
            surCharge = 0;
        }
        System.out.println("Service Charge : " + surCharge);
    }

    void calculateFinalBill() {
        finalBillAmount = billAmount + surCharge;
        System.out.println("Final Bill : " + finalBillAmount);
    }

    // DISPLAY
    void display() {
        System.out.println("customer Name : " + customerName);
        System.out.println("customer Id Number : " + customerId);
        System.out.println("unit Consumed : " + unitConsumed);

        customerName();
        calculateSurcharge();
        calculateFinalBill();

    }

    public static void main(String[] args) {
        ElectricityBill e1 = new ElectricityBill("Ram", 101, 150);
        ElectricityBill e2 = new ElectricityBill("Ram", 101, 150);

        System.out.println(" customer 1st Electricity Bill : ");
        e1.display();
        System.out.println(" customer 2nd Electricity Bill : ");
        e2.display();

    }
}
