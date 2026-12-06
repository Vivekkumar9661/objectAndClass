// Concepts
// : Parameterized constructor, this keyword, instance variables, methods and if-else.

// Create a class Shopping
// with the following instance variables:
// - String customerName
// - String productName
// - double price
// - int quantity
// - double totalAmount
// - double discount
// Requirements
// 1. Create a parameterized constructor to initialize customer name, product name, price and quantity using the this keyword.
// 2. Create a calculateTotalAmount() method to calculate the total product price.
// 3. Create a calculateDiscount() method using the following conditions:
// Total amount	Discount
// ₹5,000 or above	20%
// ₹3,000 to below ₹5,000	10%
// Below ₹3,000	5%
// 4. Create a calculateFinalBill() method to calculate the final amount after the discount.
// 5. Create a display() method to print all the details.
// 6. Create two objects with different values.
class Shopping {

    String custmoreName;
    String productName;
    double price;
    int quantity;
    double totalAmount;
    double discount;
    //double discountPercentage;
    double finalBill;

    Shopping(String custmoreName, String productName, double price, int quantity) {
        this.custmoreName = custmoreName;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;

    }
    // calculateTotalAmount

    void calculateTotalAmount() {
        totalAmount = price * quantity;
        System.out.println("Total Amount : " + totalAmount);
    }

    //calculateDiscount
    void calculateDiscount() {

        if (totalAmount >= 5000) {
            discount = totalAmount * 20 / 100;
        } else if (totalAmount >= 3000) {
            discount = totalAmount * 10 / 100;
        } else {
            discount = totalAmount * 5 / 100;
        }
        System.out.println("Total Amount Discount : " + discount);

    }

    //calculateFinalBill
    void calculateFinalBill() {

        finalBill = totalAmount - discount;

        System.out.println("Final Bill : " + finalBill);
    }

    void display() {

        System.out.println("customer Name : " + custmoreName);
        System.out.println("product Name : " + productName);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity);

        calculateTotalAmount();
        calculateDiscount();
        calculateFinalBill();

    }

    public static void main(String[] args) {
        Shopping s1 = new Shopping("Ram", "Shoes", 2500, 2);
        Shopping s2 = new Shopping("Ramesh", "Shoes", 5000, 3);

        System.out.println("Customer Detail 1st : ");
        s1.display();
        System.out.println("Customer Detail 2st : ");
        s2.display();
    }

}
