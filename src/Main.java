
import java.util.*;

/* ===================== CAR CLASS ===================== */
class Car {

    private String carId;
    private String numberPlate;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable = true;

    public Car(String carId, String numberPlate, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.numberPlate = numberPlate;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
    }

    public String getCarId() {
        return carId;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double calculatePrice(int days) {
        return basePricePerDay * days;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }

}

/* ===================== CUSTOMER CLASS ===================== */
class Customer {

    private String customerId;
    private String name;
    private String aadhar;
    private String phone;
    private String address;

    public Customer(String customerId, String name, String aadhar, String phone, String address) {
        this.customerId = customerId;
        this.name = name;
        this.aadhar = aadhar;
        this.phone = phone;
        this.address = address;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getAadhar() {
        return aadhar;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

}

/* ===================== RENTAL CLASS ===================== */
class Rental {

    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }

}

/* ===================== PAYMENT GATEWAY ===================== */
class PaymentGateway {

    static Scanner sc = new Scanner(System.in);

    public static boolean processPayment(double amount) {
        System.out.println("\n===== PAYMENT GATEWAY =====");
        System.out.println();
        System.out.println("Amount to Pay: INR " + amount);
        System.out.println();
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println();
        System.out.print("Choose payment option: ");
        int option = sc.nextInt();
        sc.nextLine();

        if (option == 1) {
            System.out.println("\nUPI Options:");
            System.out.println();
            System.out.println("1. GPay");
            System.out.println("2. PhonePe");
            System.out.println("3. Paytm");
            System.out.println();
            System.out.print("Choose UPI app: ");
            sc.nextInt();
            sc.nextLine();
        } else if (option == 2) {
            System.out.println("\nCard Options:");
            System.out.println();
            System.out.println("1. Debit Card");
            System.out.println("2. Credit Card");
            System.out.println();
            System.out.print("Choose card type: ");
            sc.nextInt();
            sc.nextLine();
        } else {
            System.out.println("Invalid payment option.");
            return false;
        }

        System.out.print("\nEnter amount: ");
        double enteredAmount = sc.nextDouble();
        sc.nextLine();

        if (enteredAmount != amount) {
            System.out.println("Amount mismatch. Payment failed.");
            return false;
        }

        System.out.println();
        int otp = (int) (Math.random() * 9000) + 1000;
        System.out.println("OTP Sent: " + otp);
        System.out.println();
        System.out.print("Enter OTP: ");
        int userOtp = sc.nextInt();
        sc.nextLine();

        if (otp == userOtp) {
            System.out.println();
            System.out.println("Payment Successful ");
            return true;
        } else {
            System.out.println();
            System.out.println("Invalid OTP ");
            return false;
        }
    }

}

/* ===================== CAR RENTAL SYSTEM ===================== */
class CarRentalSystem {

    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void rentCar(Car car, Customer customer, int days) {
        car.rent();
        rentals.add(new Rental(car, customer, days));
    }

    public void returnCar(Rental rental) {
        rental.getCar().returnCar();
        rentals.remove(rental);
    }

    private Customer findCustomerById(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) {
                return c;
            }
        }
        return null;
    }

    public void addDefaultCars() {
        addCar(new Car("C001", "TN01AB1111", "Toyota", "Camry", 60));
        addCar(new Car("C002", "TN02BC2222", "Honda", "Accord", 70));
        addCar(new Car("C003", "TN03CD3333", "Hyundai", "Verna", 55));
        addCar(new Car("C004", "TN04DE4444", "Maruti", "Swift", 40));
        addCar(new Car("C005", "TN05EF5555", "Mahindra", "Thar", 150));
        addCar(new Car("C006", "TN06FG6666", "Tata", "Nexon", 65));
        addCar(new Car("C007", "TN07GH7777", "Kia", "Seltos", 75));
        addCar(new Car("C008", "TN08HI8888", "Skoda", "Slavia", 80));
        addCar(new Car("C009", "TN09IJ9999", "Volkswagen", "Virtus", 85));
        addCar(new Car("C010", "TN10JK1010", "Renault", "Duster", 70));
    }

    private List<Rental> getRentalsByCustomer(Customer customer) {
        List<Rental> list = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
                list.add(r);
            }
        }
        return list;
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println();
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. Exit");
            System.out.println();
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            System.out.println();
            sc.nextLine();

            /* ================= RENT ================= */
            if (choice == 1) {

                Customer customer = null;

                System.out.println();
                System.out.print("Enter Customer ID (press ENTER if new customer): ");
                String customerIdInput = sc.nextLine();

                /* ===== EXISTING CUSTOMER ===== */
                if (!customerIdInput.isEmpty()) {
                    customer = findCustomerById(customerIdInput);

                    if (customer == null) {
                        System.out.println("Customer ID not found.");
                        continue;
                    }

                    System.out.println("\n--- CUSTOMER DETAILS ---");
                    System.out.println("Customer ID : " + customer.getCustomerId());
                    System.out.println("Name        : " + customer.getName());
                    System.out.println("Aadhar      : " + customer.getAadhar());
                    System.out.println("Phone       : " + customer.getPhone());
                    System.out.println("Address     : " + customer.getAddress());
                } /* ===== NEW CUSTOMER ===== */ else {
                    System.out.println();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Aadhar: ");
                    String aadhar = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    customer = new Customer(
                            "CUS" + (customers.size() + 1),
                            name, aadhar, phone, address
                    );
                    customers.add(customer);

                    System.out.println();
                    System.out.println("New customer created. ");
                    System.out.println("Customer ID: " + customer.getCustomerId());
                }

                /* ===== CAR SELECTION ===== */
                System.out.println("\nAvailable Cars:");
                System.out.println();
                for (Car c : cars) {
                    if (c.isAvailable()) {
                        System.out.println(c.getCarId() + " | " + c.getBrand() + " " + c.getModel()
                                + " | Plate: " + c.getNumberPlate());
                    }
                }

                System.out.print("\nEnter Car ID: ");
                String carId = sc.nextLine();

                System.out.print("Rental Days: ");
                int days = sc.nextInt();
                sc.nextLine();

                Car selectedCar = null;
                for (Car c : cars) {
                    if (c.getCarId().equals(carId) && c.isAvailable()) {
                        selectedCar = c;
                        break;
                    }
                }

                if (selectedCar == null) {
                    System.out.println("Invalid car selection.");
                    continue;
                }

                double total = selectedCar.calculatePrice(days);
                double advance = total / 2;

                /* ===== CONFIRMATION ===== */
                System.out.println("\n===== RENTAL SUMMARY =====");
                System.out.println();
                System.out.println("Customer ID : " + customer.getCustomerId());
                System.out.println("Name        : " + customer.getName());
                System.out.println("Car         : " + selectedCar.getBrand() + " " + selectedCar.getModel());
                System.out.println("NumberPlate : " + selectedCar.getNumberPlate());
                System.out.println("Rental Days : " + days);
                System.out.println("Total Price : INR " + total);
                System.out.println("Advance 50% : INR " + advance);

                System.out.print("\nConfirm Rental (Y/N): ");
                if (!sc.nextLine().equalsIgnoreCase("Y")) {
                    System.out.println("Rental cancelled.");
                    continue;
                }

                /* ===== PAYMENT ===== */
                if (PaymentGateway.processPayment(advance)) {
                    rentCar(selectedCar, customer, days);
                    System.out.println("Car rented successfully!");
                } else {
                    System.out.println("Payment failed. Rental cancelled.");
                }
            } /* ================= RETURN ================= */ else if (choice == 2) {

                System.out.print("Enter Customer ID (press ENTER if forgotten): ");
                String custId = sc.nextLine();

                Customer customer = null;

                /* ===== CUSTOMER VERIFICATION ===== */
                if (!custId.isEmpty()) {
                    for (Customer c : customers) {
                        if (c.getCustomerId().equals(custId)) {
                            customer = c;
                            break;
                        }
                    }
                } else {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    for (Customer c : customers) {
                        if (c.getName().equalsIgnoreCase(name)
                                && c.getPhone().equals(phone)) {
                            customer = c;
                            break;
                        }
                    }
                }

                if (customer == null) {
                    System.out.println("Customer verification failed.");
                    continue;
                }

                /* ===== FETCH CUSTOMER RENTALS ===== */
                List<Rental> customerRentals = getRentalsByCustomer(customer);

                if (customerRentals.isEmpty()) {
                    System.out.println("No active rentals found for this customer.");
                    continue;
                }

                Rental selectedRental = null;

                /* ===== MULTIPLE CARS CASE ===== */
                if (customerRentals.size() > 1) {
                    System.out.println("\nCars rented by customer:");
                    for (Rental r : customerRentals) {
                        Car car = r.getCar();
                        System.out.println(car.getCarId() + " | "
                                + car.getBrand() + " " + car.getModel()
                                + " | Plate: " + car.getNumberPlate());
                    }

                    System.out.print("\nEnter Car ID to return: ");
                    String carId = sc.nextLine();

                    for (Rental r : customerRentals) {
                        if (r.getCar().getCarId().equals(carId)) {
                            selectedRental = r;
                            break;
                        }
                    }

                    if (selectedRental == null) {
                        System.out.println("Invalid Car ID.");
                        continue;
                    }
                } /* ===== SINGLE CAR CASE ===== */ else {
                    selectedRental = customerRentals.get(0);
                }

                /* ===== PAYMENT ===== */
                double total = selectedRental.getCar()
                        .calculatePrice(selectedRental.getDays());
                double balance = total / 2;

                System.out.println("\nBalance Amount to Pay: INR " + balance);

                if (PaymentGateway.processPayment(balance)) {
                    returnCar(selectedRental);
                    System.out.println("Car returned successfully!");
                } else {
                    System.out.println("Payment failed. Car not returned.");
                }
            } else if (choice == 3) {
                System.out.println("Thank you ...");
                System.out.println("Visit Again ...");
                break;
            } else {
                System.out.println("Invalid choice...");
            }
        }
    }
}

/* ===================== MAIN ===================== */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CarRentalSystem system = new CarRentalSystem();

        // 🔹 Add 10 default cars automatically
        system.addDefaultCars();

        System.out.println();
        System.out.println("---------- Welcome to Car Rental System ------------");
        System.out.println();
        System.out.println("Login as: \n 1.Owner \n 2.Customer");
        System.out.println();
        System.out.print("Enter choice: ");
        int loginChoice = sc.nextInt();
        sc.nextLine();

        /* ============ OWNER LOGIN ============ */
        if (loginChoice == 1) {
            System.out.println("\n---- OWNER PANEL ----");
            System.out.println();
            System.out.println("-- Add Cars --");
            System.out.println();

            while (true) {
                System.out.print("Enter Car ID: ");
                String carId = sc.nextLine();

                System.out.print("Enter Number Plate: ");
                String numberPlate = sc.nextLine();

                System.out.print("Enter Brand: ");
                String brand = sc.nextLine();

                System.out.print("Enter Model: ");
                String model = sc.nextLine();

                System.out.print("Enter Price per Day: ");
                double price = sc.nextDouble();
                sc.nextLine();

                system.addCar(new Car(carId, numberPlate, brand, model, price));
                System.out.println();
                System.out.println("Car added successfully!");
                System.out.println();
                System.out.print("Add another car? (Y/N): ");
                if (!sc.nextLine().equalsIgnoreCase("Y")) {
                    break;
                }
            }

            System.out.println("\nSwitching to Customer Mode...\n");
            system.menu();
        } /* ============ CUSTOMER LOGIN ============ */ else if (loginChoice == 2) {
            system.menu();
        } else {
            System.out.println("Invalid choice.");
        }
    }
}