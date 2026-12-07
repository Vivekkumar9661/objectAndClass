//Car Rental Management System Using Java OOP

import java.util.*;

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
        System.out.println("customer Name :- " + customerName);
        System.out.println("driving License :- " + drivingLicense);
        System.out.println("car Type :- " + carType);
        System.out.println("rental Days :- " + rentalDays);
        System.out.println("distance :- " + distance);

        calculateRentPerDay();
        calculateExtraCharge();
        calculateTotalAmount();
        calculateDiscount();
        calculateGST();
        calculateFinalBill();

    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Customer Name :- ");
            String name = sc.nextLine();

            System.out.println("Enter Driving License :- ");
            String Lincense = sc.nextLine();

            System.out.println("Type Any Number To view Car Deatils : -");
            int car = sc.nextInt();
            System.out.println("1. Hatchback");
            System.out.println("2. Sedan");
            System.out.println("3. SUV");
            System.out.println("4. Luxury");

            System.out.println("Enter Your Choice :-");
            int choice = sc.nextInt();

            String carType = switch (choice) {
                case 1 ->
                    "Hatchback";
                case 2 ->
                    "Sedan";
                case 3 ->
                    "SUV";
                case 4 ->
                    "Luxury";
                default ->
                    "Invalid";
            };
            System.out.println("Enter Rental Days : - ");
            int rentalDay = sc.nextInt();

            System.out.println("Enter distance : - ");
            int distance = sc.nextInt();

            CarRental c1 = new CarRental(name, Lincense, carType, rentalDay, distance);
            c1.display();
        }
    }
}
