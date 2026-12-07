
import java.util.*;

class Hospital {

    String patientName;
    int patientId;
    int age;
    String roomType;
    int admittedDays;
    double roomChargePerDay;
    double medicineCharge;
    double doctorCharge;
    double totalAmount;
    double discount;
    double finalBill;

    Hospital(String patientName, int patientId, int age, String roomType, int admittedDays, double medicineCharge, double doctorCharge) {
        this.roomType = roomType;
        this.admittedDays = admittedDays;
        this.medicineCharge = medicineCharge;
        this.doctorCharge = doctorCharge;
        this.patientName = patientName;
        this.patientId = patientId;
        this.age = age;
    }

    void roomChargePerDay() {
        if (roomType.equalsIgnoreCase("General")) {
            roomChargePerDay = 1000;
        } else if (roomType.equalsIgnoreCase("Semi Private")) {
            roomChargePerDay = 2500;
        } else if (roomType.equalsIgnoreCase("Private")) {
            roomChargePerDay = 5000;
        } else if (roomType.equalsIgnoreCase("ICU")) {
            roomChargePerDay = 10000;
        } else {
            roomChargePerDay = 0;
        }
        System.out.println("Room Charge Per Day" + roomChargePerDay);
    }

    void calculateDiscount() {
        if (totalAmount >= 50000) {
            discount = totalAmount * 15 / 100;
        } else if (totalAmount <= 25000 && totalAmount >= 50000) {
            discount = totalAmount * 10 / 100;
        } else if (totalAmount <= 10000 && totalAmount >= 25000) {
            discount = totalAmount * 5 / 100;
        } else if (totalAmount <= 10000) {
            discount = 0;
        } else {
            System.out.println("Invalid");
        }
        System.out.println("Total Discount" + discount);
    }

    void calculateTotalAmount() {
        totalAmount = (roomChargePerDay * admittedDays) + medicineCharge + doctorCharge;
        System.out.println("Total Amount :- " + totalAmount);
    }

    void calculateFinalBill() {
        finalBill = totalAmount - discount;
        System.out.println("Final Bill :- " + finalBill);
    }

    void display() {

        System.out.println("\n========== HOSPITAL FINAL BILL ==========");

        System.out.println("Patient Name :- " + patientName);
        System.out.println("Patient ID :- " + patientId);
        System.out.println("Patient Age :- " + age);
        System.out.println("Room Type :- " + roomType);
        System.out.println("Admitted Days :- " + admittedDays);
        System.out.println("Medicine Charge :- " + medicineCharge);
        System.out.println("Doctor Charge :- " + doctorCharge);

        roomChargePerDay();
        calculateTotalAmount();
        calculateDiscount();
        calculateFinalBill();

        System.out.println("\n========== HOSPITAL FINAL BILL ==========");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter Patient Name :- ");
            String name = sc.nextLine();

            System.out.println("Enter Patient Id :- ");
            int id = sc.nextInt();

            System.out.println("Enter Patient Age :- ");
            int age = sc.nextInt();

            System.out.println("\n Select Room Type :- ");

            System.out.println("1. Genral :- ");
            System.out.println("2. Semi Private:- ");
            System.out.println("3. Private:- ");
            System.out.println("4. ICU :- ");

            System.out.println("Enter Your Choice :-");
            int choice = sc.nextInt();

            String roomType;
            if (choice == 1) {
                roomType = "General";
            } else if (choice == 2) {
                roomType = "Semi Private";
            } else if (choice == 3) {
                roomType = "Private";
            } else if (choice == 4) {
                roomType = "ICU";
            } else {
                roomType = "Invalid";
            }

            System.out.println("Enter Admitted Days :-");
            int days = sc.nextInt();

            System.out.println("Enter Medicine Charge :-");
            int medicineCharge = sc.nextInt();

            System.out.println("Enter Doctor Charge :-");
            int doctorCharge = sc.nextInt();

            Hospital h1 = new Hospital(name, id, age, roomType,
                    days, medicineCharge, doctorCharge);

            h1.display();

            sc.close();
        }

    }
}
