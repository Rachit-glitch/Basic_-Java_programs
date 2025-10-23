/**
 Rachit Sanjel
 */
public class BookTester {

    public static void main(String[] args) {
        header("Construct 3 Books");

        //  Default constructor
        Book b1 = new Book();
        show("b1 (default)", b1);

        //  Parameterized constructor (all valid)
        Book b2 = new Book("Clean Code", "Robert C. Martin", 464, 37.50);
        show("b2 (valid params)", b2);

        //  Parameterized constructor with invalid values -> should fall back to defaults
        Book b3 = new Book("No", null, -10, -5.0); 
        show("b3 (invalid params -> defaults)", b3);

        header("Accessors & Mutators");
        // Demonstrate getters
        System.out.println("b2 title (getTitle): " + b2.getTitle());
        System.out.println("b2 pages (getPages): " + b2.getPages());

        // Demonstrate setters with valid updates
        b1.setTitle("Head First Java");
        b1.setAuthor("Kathy Sierra");
        b1.setPages(720);
        b1.setPrice(29.99);
        show("b1 after valid setters", b1);

        // Demonstrate setters with invalid inputs (should revert to defaults)
        b1.setTitle("Hi");      // invalid (<3 chars) -> default title
        b1.setAuthor(null);     // invalid (null) -> default author
        b1.setPages(0);         // invalid -> default pages
        b1.setPrice(-1.0);      // invalid -> default price
        show("b1 after invalid setters (defaults applied)", b1);

        header("toString & equals");
        // toString is already shown via show()
        Book b2Copy = new Book("Clean Code", "Robert C. Martin", 464, 37.50);
        System.out.println("b2 equals b2Copy? " + b2.equals(b2Copy)); 
        System.out.println("b2 equals b3? " + b2.equals(b3));         

        header("Bonus methods");
        // applyDiscount
        Book sale = new Book("Algorithms", "CLRS", 1312, 100.00);
        System.out.println("Before discount: " + sale);
        sale.applyDiscount(15.0); // 15% off
        System.out.println("After 15% discount: " + sale);
        sale.applyDiscount(200.0); 
        System.out.println("After 200% discount (clamped): " + sale);

        // isThick default and custom threshold
        System.out.println("\"" + b2.getTitle() + "\" is thick (default>300)? " + b2.isThick());
        System.out.println("\"" + b2.getTitle() + "\" is thick (>450)? " + b2.isThick(450));
    }

    // ---- helper methods (organization beyond main for style points) ----

    private static void header(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void show(String label, Book b) {
        System.out.println(label + " -> " + b.toString());
    }
}
