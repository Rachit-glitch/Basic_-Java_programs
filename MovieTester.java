
//  Rachit Sanjel


public class MovieTester {
    public static void main(String[] args) {

        // default constructor
        Movie m1 = new Movie();
        System.out.println("m1 (default) -> " + m1);

        // parameterized constructor with valid data
        Movie m2 = new Movie("Inception", "Christopher Nolan", 148, 8.8, Movie.Genre.SCIFI);
        System.out.println("m2 (valid)   -> " + m2);

        // parameterized constructor with invalid values (falls back to defaults)
        Movie m3 = new Movie("It", null, 1000, -5.0, null);
        System.out.println("m3 (mixed)   -> " + m3);

        // static counter and factory usage
        System.out.println("Total movies so far: " + Movie.getTotalMovies());
        Movie m4 = Movie.create("Spirited Away", "Hayao Miyazaki", 125, 9.0, Movie.Genre.DRAMA);
        System.out.println("m4 (factory) -> " + m4);
        System.out.println("Total movies now: " + Movie.getTotalMovies());

        // setters with validation
        m1.setTitle("Up");
        m1.setDirector("Pete Docter");
        m1.setDuration(96);
        m1.setRating(8.2);
        m1.setGenre(Movie.Genre.COMEDY);
        System.out.println("m1 after setters -> " + m1);

        // invalid setters revert to defaults
        m1.setTitle("No");      
        m1.setDirector(null);   
        m1.setDuration(5);      
        m1.setRating(99.0);
        m1.setGenre(null);      
        System.out.println("m1 after bad setters -> " + m1);

        // method overloading: watch
        m2.watch();
        m2.watch("Netflix");

        // method overloading: rateMovie
        m2.rateMovie(9.3); 
        System.out.println("m2 after rateMovie(9.3) -> " + m2);
        m2.rateMovie(5);   
        System.out.println("m2 after rateMovie(5 stars) -> " + m2);

        // discount on rating (clamped at 0.0)
        m2.applyDiscount(20.0);
        System.out.println("m2 after 20% discount -> " + m2);
        m2.applyDiscount(500.0);
        System.out.println("m2 after 500% discount -> " + m2);

        // isLongMovie checks
        System.out.println("Is m2 long? " + m2.isLongMovie());
        System.out.println("Is m4 long? " + m4.isLongMovie());

        // equals: compare identical movies, then change one
        Movie m4Clone = new Movie("Spirited Away", "Hayao Miyazaki", 125, 9.0, Movie.Genre.DRAMA);
        System.out.println("m4 equals m4Clone? " + m4.equals(m4Clone)); 
        m4Clone.rateMovie(8.0);
        System.out.println("m4 equals m4Clone after change? " + m4.equals(m4Clone)); 

        // minutesToHoursMinutes demo
        System.out.println("125 minutes -> " + Movie.minutesToHoursMinutes(125));
    }
}
