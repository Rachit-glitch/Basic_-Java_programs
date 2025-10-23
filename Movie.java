
//  Rachit Sanjel


public class Movie {

    // defaults
    private static final String DEFAULT_TITLE    = "Unknown";
    private static final String DEFAULT_DIRECTOR = "Anonymous";
    private static final int    DEFAULT_DURATION = 90;     
    private static final double DEFAULT_RATING   = 0.0;    
    private static final Genre  DEFAULT_GENRE    = Genre.UNKNOWN;

    // enum with at least five values plus unknown
    public enum Genre {
        UNKNOWN, ACTION, DRAMA, COMEDY, HORROR, SCIFI
    }

    // instance variables
    private String title;
    private String director;
    private int duration;         
    private double rating;        
    private Genre genre;

    // static counter of created movies
    private static int totalMovies = 0;

    // default constructor: assign defaults and count
    public Movie() {
        this.title    = DEFAULT_TITLE;
        this.director = DEFAULT_DIRECTOR;
        this.duration = DEFAULT_DURATION;
        this.rating   = DEFAULT_RATING;
        this.genre    = DEFAULT_GENRE;
        totalMovies++;
    }

    // parameterized constructor: validate each field before assigning
    public Movie(String title, String director, int duration, double rating, Genre genre) {
        this.title    = isValidTitle(title)       ? title    : DEFAULT_TITLE;
        this.director = isValidDirector(director) ? director : DEFAULT_DIRECTOR;
        this.duration = isValidDuration(duration) ? duration : DEFAULT_DURATION;
        this.rating   = isValidRating(rating)     ? rating   : DEFAULT_RATING;
        this.genre    = (genre != null) ? genre : DEFAULT_GENRE;
        totalMovies++;
    }

    // static methods
    public static int getTotalMovies() {
        return totalMovies;
    }

    // factory that returns a new Movie
    public static Movie create(String title, String director, int duration, double rating, Genre genre) {
        return new Movie(title, director, duration, rating, genre);
    }

    
    public static String minutesToHoursMinutes(int minutes) {
        if (minutes < 0) minutes = 0;
        int h = minutes / 60;
        int m = minutes % 60;
        return h + "h " + m + "m";
    }

    // accessors
    public String getTitle()    { return title; }
    public String getDirector() { return director; }
    public int    getDuration() { return duration; }
    public double getRating()   { return rating; }
    public Genre  getGenre()    { return genre; }

    // mutators (invalid input falls back to defaults)
    public void setTitle(String title) {
        this.title = isValidTitle(title) ? title : DEFAULT_TITLE;
    }

    public void setDirector(String director) {
        this.director = isValidDirector(director) ? director : DEFAULT_DIRECTOR;
    }

    public void setDuration(int duration) {
        this.duration = isValidDuration(duration) ? duration : DEFAULT_DURATION;
    }

    public void setRating(double rating) {
        this.rating = isValidRating(rating) ? rating : DEFAULT_RATING;
    }

    public void setGenre(Genre genre) {
        this.genre = (genre != null) ? genre : DEFAULT_GENRE;
    }

    // method overloading: watch
    public void watch() {
        System.out.println("Watching \"" + title + "\".");
    }

    public void watch(String platform) {
        System.out.println("Watching \"" + title + "\" on " + platform + ".");
    }

    // method overloading: rateMovie
    public void rateMovie(double rating) {
        setRating(rating); 
    }

    public void rateMovie(int stars) {
        if (stars >= 1 && stars <= 5) {
            setRating(stars * 2.0); 
        } else {
            setRating(DEFAULT_RATING);
        }
    }

    // lowers rating by a percentage; never below 0.0
    public void applyDiscount(double percentage) {
        if (percentage <= 0) return;
        double reduced = rating - (rating * (percentage / 100.0));
        rating = Math.max(0.0, reduced);
    }

    // long movie if duration > 150
    public boolean isLongMovie() {
        return duration > 150;
    }

    // string with all details
    @Override
    public String toString() {
        return "Title: " + title
            + ", Director: " + director
            + ", Genre: " + genre
            + ", Duration: " + duration + " min (" + minutesToHoursMinutes(duration) + ")"
            + ", Rating: " + rating;
    }

    // equal if every attribute matches exactly
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;
        Movie other = (Movie) o;
        return duration == other.duration
            && Double.compare(rating, other.rating) == 0
            && title.equals(other.title)
            && director.equals(other.director)
            && genre == other.genre;
    }

    @Override
    public int hashCode() {
        int result = title.hashCode();
        result = 31 * result + director.hashCode();
        result = 31 * result + duration;
        long bits = Double.doubleToLongBits(rating);
        result = 31 * result + (int)(bits ^ (bits >>> 32));
        result = 31 * result + genre.ordinal();
        return result;
    }

    // validation helpers
    private static boolean isValidTitle(String t) {
        return t != null && t.trim().length() >= 3;
    }
    private static boolean isValidDirector(String d) {
        return d != null;
    }
    private static boolean isValidDuration(int mins) {
        return mins >= 30 && mins <= 300;
    }
    private static boolean isValidRating(double r) {
        return r >= 0.0 && r <= 10.0;
    }
}
