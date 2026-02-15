public class Customer {
    private int customerId; // by using private we are encapsulating Customer Data.
    private char pickup;
    private char drop;
    private int pickupTime;

    Customer(int customerId, char pickup, char drop, int pickupTime){
         this.customerId = customerId;
         this.pickup = pickup;
         this.drop = drop;
         this.pickupTime = pickupTime;
     }// constructor to create customer object.

    public int getCustomerId() {
        return customerId;
    }

    public char getPickup() {
        return pickup;
    }

    public char getDrop() {
        return drop;
    }

    public int getPickupTime() {
        return pickupTime;
    }
}
