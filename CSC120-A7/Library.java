import java.util.Hashtable;
import java.util.Enumeration;

public class Library extends Building implements LibraryRequirements {

    // Hashtable that maps a book title (key) to its availability (value).
    private Hashtable<String, Boolean> collection;

    public Library(String name, String address, int nFloors) {
        super(name, address, nFloors); // Call Building constructor
        this.collection = new Hashtable<String, Boolean>(); // Initialize collection
        
    }

    @Override
    public void addTitle(String title) {
        collection.put(title, true);
        System.out.println("Added title: " + title);
    }

    @Override
    public String removeTitle(String title) {
        if (collection.containsKey(title)) {
            collection.remove(title);
            System.out.println("Removed title: " + title);
            return title;
        } else {
            System.out.println("Title not found: " + title);
            return null;
        }
    }

    @Override
    public void checkOut(String title) {
        if (collection.containsKey(title) && collection.get(title)) {
            collection.replace(title, false);
            System.out.println("Checked out: " + title);
        } else {
            System.out.println("Title is not available for checkout: " + title);
        }
    }

    @Override
    public void returnBook(String title) {
        if (collection.containsKey(title) && !collection.get(title)) {
            collection.replace(title, true);
            System.out.println("Returned: " + title);
        } else {
            System.out.println("Title was not checked out: " + title);
        }
    }

    @Override
    public boolean containsTitle(String title) {
        return collection.containsKey(title);
    }

    @Override
    public boolean isAvailable(String title) {
        if (collection.containsKey(title)) {
            return collection.get(title);
        }
        return false;
    }

    @Override
    public void printCollection() {
        System.out.println("Library Collection:");
        Enumeration<String> titles = collection.keys();
        while (titles.hasMoreElements()) {
            String title = titles.nextElement();
            String status = collection.get(title) ? "Available" : "Checked Out";
            System.out.println(" - " + title + " (" + status + ")");
        }
    }

    public static void main(String[] args) {
        Library myLibrary = new Library("Central Library", "456 College Ave", 2);
        myLibrary.addTitle("The Lorax by Dr. Seuss");
        myLibrary.addTitle("1984 by George Orwell");
        myLibrary.addTitle("Moby Dick by Herman Melville");

        myLibrary.printCollection();

        myLibrary.checkOut("1984 by George Orwell");
        myLibrary.printCollection();

        myLibrary.returnBook("1984 by George Orwell");
        myLibrary.printCollection();

        myLibrary.removeTitle("Moby Dick by Herman Melville");
        myLibrary.printCollection();
    }
}
