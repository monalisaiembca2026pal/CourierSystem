import java.util.*;
// Enum for transport media
enum TransportMode {
 TRAIN, CAR, FLIGHT, SHIP
}
// Custom Exception for invalid transport
class InvalidTransportException extends Exception {
 public InvalidTransportException(String msg) {
 super(msg);
 }
}
// Custom Exception for invalid weight
class InvalidWeightException extends Exception {
 public InvalidWeightException(String msg) {
 super(msg);
 }
}
// Interface for courier operations
interface CourierService {
 double calculateCharges();
 void displayDetails();
}
// Courier class implementing interface
class Courier implements CourierService {
 private int courierId;
 private String sender;
 private String receiver;
 private double weight;
 private TransportMode mode;
 private double charges;
 public Courier(int courierId, String sender, String receiver, double weight, String modeStr) throws InvalidTransportException,InvalidWeightException {
 this.courierId = courierId;
 this.sender = sender;
 this.receiver = receiver;
 setWeight(weight);
 setTransportMode(modeStr);
 this.charges = calculateCharges();
 }
 private void setTransportMode(String modeStr) throws InvalidTransportException {
 try {
 this.mode = TransportMode.valueOf(modeStr.toUpperCase());
 } catch (IllegalArgumentException e) {
 throw new InvalidTransportException("Transport Mode " + modeStr + " is not available!");
 }
 }
 private void setWeight(double weight) throws InvalidWeightException {
 if (weight <= 0) {
 throw new InvalidWeightException("Weight must be greater than 0!");
 } else if (weight > 100) {
 throw new InvalidWeightException("Weight exceeds maximum limit (100kg)!");
 }
 this.weight = weight;
 }
 // Charges depend on mode
 @Override
 public double calculateCharges() {
 double rate;
 switch (mode) {
 case TRAIN: rate = 10; break;
 case CAR: rate = 15; break;
 case FLIGHT: rate = 30; break;
 case SHIP: rate = 8; break;
 default: rate = 0;
 }
 return weight * rate;
 }
 @Override
 public void displayDetails() {
 System.out.println("Courier ID: " + courierId);
 System.out.println("Sender: " + sender);
 System.out.println("Receiver: " + receiver);
 System.out.println("Weight: " + weight + "kg");
 System.out.println("Transport: " + mode);
 System.out.println("Charges: ₹" + charges);
 System.out.println("-----------------------------------");
 }
}
// Main Driver
public class CourierSystem {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 Courier[] couriers = new Courier[5];
 int count = 0;
 while (true) {
 try {
 System.out.print("\nEnter Courier ID: ");
 int id = sc.nextInt();
 sc.nextLine();
 System.out.print("Enter Sender Name: ");
 String sender = sc.nextLine();
 System.out.print("Enter Receiver Name: ");
 String receiver = sc.nextLine();
 System.out.print("Enter Weight (kg): ");
 double weight = sc.nextDouble();
 sc.nextLine();
 System.out.print("Enter Transport Mode(TRAIN/CAR/FLIGHT/SHIP): ");
 String mode = sc.nextLine();
 couriers[count] = new Courier(id, sender, receiver, weight,mode);
 count++;
 } catch (InvalidTransportException | InvalidWeightException e) {
 System.out.println("Error: " + e.getMessage());
 } catch (ArrayIndexOutOfBoundsException e) {
 System.out.println("Courier storage is full! Cannot add more.");
 break;
 } catch (Exception e) {
 System.out.println("Unexpected Error: " + e);
 }
 System.out.print("Do you want to add another courier? (yes/no):");
 String choice = sc.nextLine();
 if (!choice.equalsIgnoreCase("yes")) break;
 }
 System.out.println("\n--- Courier Details ---");
 for (int i = 0; i < count; i++) {
 couriers[i].displayDetails();
 }
 sc.close();
 }
}
 