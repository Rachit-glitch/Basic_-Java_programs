/**

Rachit Sanjel

 */
public class Book {


    private static final String DEFAULT_TITLE  = "Unknown";
    private static final String DEFAULT_AUTHOR = "Anonymous";
    private static final int    DEFAULT_PAGES  = 100;
    private static final double DEFAULT_PRICE  = 0.0;

    // instance variables 
    private String title;
    private String author;  
    private int pages;
    private double price;   

    
    public Book() {
        
        this.title  = DEFAULT_TITLE;
        this.author = DEFAULT_AUTHOR;
        this.pages  = DEFAULT_PAGES;
        this.price  = DEFAULT_PRICE;
    }


    public Book(String title, String author, int pages, double price) {
        //  each field validated independently to meet spec.
        this.title  = isValidTitle(title)     ? title  : DEFAULT_TITLE;
        this.author = isValidAuthor(author)   ? author : DEFAULT_AUTHOR;
        this.pages  = isValidPages(pages)     ? pages  : DEFAULT_PAGES;
        this.price  = isValidPrice(price)     ? price  : DEFAULT_PRICE;
    }

    // ---- accessors (getters) ----
    public String getTitle()  { return title;  }
    public String getAuthor() { return author; }
    public int    getPages()  { return pages;  }
    public double getPrice()  { return price;  }


    public void setTitle(String title) {
        //  title must be non-null and at least 3 characters.
        this.title = isValidTitle(title) ? title : DEFAULT_TITLE;
    }

    public void setAuthor(String author) {
        //  author must be non-null (no length requirement in spec).
        this.author = isValidAuthor(author) ? author : DEFAULT_AUTHOR;
    }

    public void setPages(int pages) {
        //  pages must be between 1 and 10,000.
        this.pages = isValidPages(pages) ? pages : DEFAULT_PAGES;
    }

    public void setPrice(double price) {
        // price must be non-negative.
        this.price = isValidPrice(price) ? price : DEFAULT_PRICE;
    }


    @Override
    public String toString() {
        return "Title: " + title
             + ", Author: " + author
             + ", Pages: " + pages
             + ", Price: " + price;
    }

    // ---- equals: true if all instance variables match; otherwise false ----
    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Book)) return false;
        Book other = (Book) obj;

        // Strings: use equals; int: == ; double: use Double.compare for exact match per spec.
        return this.pages == other.pages
            && java.util.Objects.equals(this.title, other.title)
            && java.util.Objects.equals(this.author, other.author)
            && Double.compare(this.price, other.price) == 0;
    }


    @Override
    public int hashCode() {
        return java.util.Objects.hash(title, author, pages, price);
    }

    // bonus 1: apply percentage discount, clamped so price never below 0 
    public void applyDiscount(double percent) {

        if (percent <= 0) return;
        double discounted = price - (price * (percent / 100.0));
        this.price = Math.max(0.0, discounted);
    }


    // A book is considered "thick" if pages > 300 by default.
    public boolean isThick() {
        return isThick(300);
    }

    // Overload: caller may choose a custom threshold.
    public boolean isThick(int threshold) {
        return this.pages > threshold;
    }

    // ---- private validation helpers (keeps logic tidy & reused) ----
    private static boolean isValidTitle(String t) {
        return t != null && t.trim().length() >= 3;
    }
    private static boolean isValidAuthor(String a) {
        return a != null;
    }
    private static boolean isValidPages(int p) {
        return p >= 1 && p <= 10_000;
    }
    private static boolean isValidPrice(double pr) {
        return pr >= 0.0;
    }
}
