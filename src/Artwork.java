/**
 * Artwork - a painting, sculpture, etc. made by an Artist.
 * Demonstrates: association with another class (Artist),
 * validation, comparison of objects, equals vs ==.
 */
public class Artwork {
    private static int count = 0;

    private final int id;
    private String title;
    private Artist artist;         // reference to another object
    private int year;
    private double price;          // in USD
    private boolean onDisplay;

    public Artwork(String title, Artist artist, int year, double price) {
        count++;
        this.id = count;
        setTitle(title);
        setArtist(artist);
        setYear(year);
        setPrice(price);
        this.onDisplay = false;
    }

    // constructor chaining: price is not known yet
    public Artwork(String title, Artist artist, int year) {
        this(title, artist, year, 0.0);
    }

    // ---------- getters ----------
    public int getId() { return id; }
    public String getTitle() { return title; }
    public Artist getArtist() { return artist; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public boolean isOnDisplay() { return onDisplay; }

    // ---------- setters with validation ----------
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        this.title = title;
    }

    public void setArtist(Artist artist) {
        if (artist == null) {
            throw new IllegalArgumentException("Artwork must have an artist");
        }
        this.artist = artist;
    }

    public void setYear(int year) {
        if (year < 0 || year > 2026) {
            throw new IllegalArgumentException("Year must be between 0 and 2026");
        }
        this.year = year;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.price = price;
    }

    // ---------- behaviour ----------
    public void putOnDisplay() { onDisplay = true; }
    public void removeFromDisplay() { onDisplay = false; }

    /** Number of years since the artwork was created. */
    public int ageIn(int currentYear) {
        return currentYear - year;
    }

    /** Comparison 1: by price. */
    public boolean isMoreExpensiveThan(Artwork other) {
        return this.price > other.price;
    }

    /** Comparison 2: by creation year. */
    public boolean isOlderThan(Artwork other) {
        return this.year < other.year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artwork)) return false;
        Artwork other = (Artwork) o;
        return title.equals(other.title) && artist.equals(other.artist) && year == other.year;
    }

    @Override
    public int hashCode() {
        return title.hashCode() * 31 + year;
    }

    @Override
    public String toString() {
        return "Artwork{id=" + id + ", \"" + title + "\" by " + artist.getName()
                + ", " + year + ", $" + String.format("%,.2f", price)
                + ", onDisplay=" + onDisplay + "}";
    }
}
