
public class Cafe extends Building implements CafeRequirements {

    // Inventory attributes
    private int nCoffeeOunces; // Ounces of coffee remaining
    private int nSugarPackets; // Sugar packets remaining
    private int nCreams;       // Cream "splashes" remaining
    private int nCups;         // Cups remaining

    
    public Cafe(String name, String address, int nFloors, int nCoffeeOunces, int nSugarPackets, int nCreams, int nCups) {
        super(name, address, nFloors); // Call Building constructor
        this.nCoffeeOunces = nCoffeeOunces;
        this.nSugarPackets = nSugarPackets;
        this.nCreams = nCreams;
        this.nCups = nCups;
        
    }
    
   
    @Override
    public void sellCoffee(int size, int nSugarPackets, int nCreams) {
        // Check if there is enough inventory; if not, restock.
        if (this.nCoffeeOunces < size || this.nSugarPackets < nSugarPackets || 
            this.nCreams < nCreams || this.nCups < 1) {
            System.out.println("Not enough inventory. Restocking...");
            restock(100, 50, 50, 30); // Example restock values; adjust as needed.
        }
        // Decrease inventory according to the order.
        this.nCoffeeOunces -= size;
        this.nSugarPackets -= nSugarPackets;
        this.nCreams -= nCreams;
        this.nCups -= 1;
        System.out.println("Sold a " + size + "oz coffee with " + nSugarPackets + " sugar packet(s) and " + nCreams + " cream(s).");
    }
    
   
    private void restock(int nCoffeeOunces, int nSugarPackets, int nCreams, int nCups) {
        this.nCoffeeOunces += nCoffeeOunces;
        this.nSugarPackets += nSugarPackets;
        this.nCreams += nCreams;
        this.nCups += nCups;
        System.out.println("Restocked inventory.");
    }
    
    
    public static void main(String[] args) {
        Cafe myCafe = new Cafe("Campus Cafe", "789 University Blvd", 1, 50, 20, 20, 10);
        myCafe.sellCoffee(12, 2, 1);
        System.out.println("Remaining coffee ounces: " + myCafe.nCoffeeOunces);
        System.out.println("Remaining sugar packets: " + myCafe.nSugarPackets);
        System.out.println("Remaining creams: " + myCafe.nCreams);
        System.out.println("Remaining cups: " + myCafe.nCups);
    }
}
