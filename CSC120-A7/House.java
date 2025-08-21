import java.util.ArrayList;


public class House extends Building implements HouseRequirements {

    // Attributes
    private ArrayList<String> residents;
    private boolean hasDiningRoom;
    
    // Constructor
    public House(String name, String address, int nFloors, boolean hasDiningRoom) {
        super(name, address, nFloors);
        this.hasDiningRoom = hasDiningRoom;
        this.residents = new ArrayList<String>();
    }
    
    
    
    public boolean hasDiningRoom() {
        return this.hasDiningRoom;
    }
    
    public int nResidents() {
        return this.residents.size();
    }
    
    public void moveIn(String name) {
        if (!residents.contains(name)) {
            residents.add(name);
            System.out.println(name + " has moved in.");
        } else {
            System.out.println(name + " is already a resident.");
        }
    }
    
    public String moveOut(String name) throws IllegalArgumentException {
        if (residents.contains(name)) {
            residents.remove(name);
            System.out.println(name + " has moved out.");
            return name;
        } else {
            throw new IllegalArgumentException(name + " is not a resident.");
        }
    }
    
    public boolean isResident(String name) {
        return residents.contains(name);
    }
    
    
        public static void main(String[] args) {
        House myHouse = new House("Maple House", "123 Main St", 2, true);
        Student alice = new Student(null, null, 0);
        Student bob = new Student(null, null, 0);
        
        myHouse.moveIn(alice);
        myHouse.moveIn(bob);
        System.out.println("Number of residents: " + myHouse.nResidents());
        System.out.println("Has dining room? " + myHouse.hasDiningRoom());
        
        myHouse.moveOut(alice);
        System.out.println("Is Alice a resident? " + myHouse.isResident(alice));
    }



        @Override
        public void moveIn(Student s) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'moveIn'");
        }



        @Override
        public Student moveOut(Student s) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'moveOut'");
        }



        @Override
        public boolean isResident(Student s) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'isResident'");
        }
}
