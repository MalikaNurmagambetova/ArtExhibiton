/**
 * Artist - a person who creates artworks.
 * Demonstrates: private fields, constructors, constructor chaining,
 * getters/setters with validation, static counter, toString, equals.
 */
public class Artist {
    // static field: belongs to the class, shared by all artists
    private static int count = 0;

    private final int id;          // unique number, never changes (no setter)
    private String name;
    private String country;
    private int birthYear;

    // full constructor
    public Artist(String name, String country, int birthYear) {
        count++;
        this.id = count;
        setName(name);             // reuse validation from setters
        setCountry(country);
        setBirthYear(birthYear);
    }

    // short constructor (constructor chaining with this(...))
    public Artist(String name) {
        this(name, "Unknown", 1900);
    }

    // ---------- getters ----------
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public int getBirthYear() { return birthYear; }

    // ---------- setters with validation ----------
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Artist name must not be empty");
        }
        this.name = name;
    }

    public void setCountry(String country) {
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country must not be empty");
        }
        this.country = country;
    }

    public void setBirthYear(int birthYear) {
        if (birthYear < 1000 || birthYear > 2026) {
            throw new IllegalArgumentException("Birth year must be between 1000 and 2026");
        }
        this.birthYear = birthYear;
    }

    // ---------- other methods ----------
    public static int getCount() { return count; }

    /** Age of the artist in a given year. */
    public int ageIn(int year) {
        return year - birthYear;
    }

    /** true if this artist is older than the other one. */
    public boolean isOlderThan(Artist other) {
        return this.birthYear < other.birthYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artist)) return false;
        Artist other = (Artist) o;
        return name.equals(other.name) && birthYear == other.birthYear;
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + birthYear;
    }

    @Override
    public String toString() {
        return "Artist{id=" + id + ", name=" + name + ", country=" + country
                + ", born=" + birthYear + "}";
    }
}
