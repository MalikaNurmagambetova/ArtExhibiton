/**
 * Gallery - a place that holds an exhibition of artworks.
 * Demonstrates: array of objects inside a class, methods that work
 * with other objects, search, loops.
 */
public class Gallery {
    private String name;
    private String city;
    private Artwork[] artworks;    // storage for artworks
    private int size;              // how many artworks are stored now

    public Gallery(String name, String city, int capacity) {
        setName(name);
        setCity(city);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.artworks = new Artwork[capacity];
        this.size = 0;
    }

    public Gallery(String name, String city) {
        this(name, city, 10);
    }

    // ---------- getters / setters ----------
    public String getName() { return name; }
    public String getCity() { return city; }
    public int getSize() { return size; }
    public int getCapacity() { return artworks.length; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Gallery name must not be empty");
        }
        this.name = name;
    }

    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City must not be empty");
        }
        this.city = city;
    }

    // ---------- behaviour ----------
    /** Adds an artwork and puts it on display. Returns false if the gallery is full. */
    public boolean addArtwork(Artwork a) {
        if (a == null || size == artworks.length) {
            return false;
        }
        artworks[size] = a;
        size++;
        a.putOnDisplay();
        return true;
    }

    /** Removes an artwork by id. Returns true if it was found. */
    public boolean removeArtwork(int id) {
        for (int i = 0; i < size; i++) {
            if (artworks[i].getId() == id) {
                artworks[i].removeFromDisplay();
                // shift the rest to the left
                for (int j = i; j < size - 1; j++) {
                    artworks[j] = artworks[j + 1];
                }
                artworks[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    /** Total price of all artworks in the gallery. */
    public double totalValue() {
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += artworks[i].getPrice();
        }
        return sum;
    }

    /** The most expensive artwork (or null if the gallery is empty). */
    public Artwork mostExpensive() {
        if (size == 0) return null;
        Artwork best = artworks[0];
        for (int i = 1; i < size; i++) {
            if (artworks[i].isMoreExpensiveThan(best)) {
                best = artworks[i];
            }
        }
        return best;
    }

    /** Counts artworks of the given artist. */
    public int countByArtist(Artist artist) {
        int result = 0;
        for (int i = 0; i < size; i++) {
            if (artworks[i].getArtist().equals(artist)) {
                result++;
            }
        }
        return result;
    }

    /** Prints all artworks to the console. */
    public void printExhibition() {
        System.out.println("=== " + name + " (" + city + ") - " + size + "/" + artworks.length + " artworks ===");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + artworks[i]);
        }
    }

    @Override
    public String toString() {
        return "Gallery{name=" + name + ", city=" + city + ", artworks=" + size + "/" + artworks.length + "}";
    }
}
