//Car Rental Management System Using Java OOP

class CarRental {

    String customerName;
    String drivingLicense;
    String carType;
    int rentalDays;
    double distance;
    double rentPerDay;
    double extraCharge;
    double totalAmount;
    double discount;
    double gst;
    double finalBill;

    CarRental(String customerName, String drivingLicense, String carType, int rentalDays, double distance) {
        this.customerName = customerName;
        this.drivingLicense = drivingLicense;
        this.carType = carType;
        this.rentalDays = rentalDays;
        this.distance = distance;
    }

    void calculateRentPerDay() {
        if (carType.equalsIgnoreCase("Hatchback")) {
            rentPerDay = 1200;
        } else if (carType.equalsIgnoreCase("Sedan")) {
            rentPerDay = 2000;
        } else if (carType.equalsIgnoreCase("Suv")) {
            rentPerDay = 3500;
        } else if (carType.equalsIgnoreCase("Luxury")) {
            rentPerDay = 6000;
        } else {
            System.out.println("Invalid Car Type");
        }

    }

    void calculateExtraCharge() {
        if (distance <= 100) {
            extraCharge = 0;
        } else {
            extraCharge = distance * 10;
        }
        System.out.println("Extra Charge :- " + extraCharge);

    }

    void calculateTotalAmount() {
        totalAmount = (rentPerDay * rentalDays) + extraCharge;
        System.out.println("Total Amount : - " + totalAmount);
    }

    void calculateDiscount() {
        if (totalAmount >= 20000) {
            discount = totalAmount * 15 / 100;
        } else if (totalAmount >= 10000 && totalAmount <= 20000) {
            discount = totalAmount * 10 / 100;
        } else if (totalAmount <= 5000 && totalAmount >= 10000) {
            discount = totalAmount * 5 / 100;
        } else {
            discount = 0;
        }

        System.out.println("Total Amount :- " + totalAmount);
    }

    void calculateGST() {
        gst = (totalAmount - discount) * 18 / 100;
        System.out.println("GST : - " + gst);
    }

    void calculateFinalBill() {
        finalBill = totalAmount - discount + gst;
        System.out.println("Final Bill :- " + finalBill);
    }

    void display() {
    }
}
