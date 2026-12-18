/**
 * Main - creates objects, prints them and compares them.
 * Run this file to see the result of the whole project.
 */
public class Main {
    public static void main(String[] args) {
        Artist vanGogh = new Artist("Vincent van Gogh", "Netherlands", 1853);
        Artist monet = new Artist("Claude Monet", "France", 1840);
        Artist unknown = new Artist("Anonymous");

        System.out.println("--- Artists ---");
        System.out.println(vanGogh);
        System.out.println(monet);
        System.out.println(unknown);
        System.out.println("Total artists created: " + Artist.getCount());

        Artwork a1 = new Artwork("The Starry Night", vanGogh, 1889, 100_000_000);
        Artwork a2 = new Artwork("Sunflowers", vanGogh, 1888, 80_000_000);
        Artwork a3 = new Artwork("Impression, Sunrise", monet, 1872, 60_000_000);
        System.out.println();
        System.out.println("--- Artworks ---");
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);

        Gallery gallery = new Gallery("Impressionism Hall", "Astana", 5);
        gallery.addArtwork(a1);
        gallery.addArtwork(a2);
        gallery.addArtwork(a3);

        System.out.println();
        gallery.printExhibition();
        System.out.println("Total value: $" + String.format("%,.2f", gallery.totalValue()));
        System.out.println("Most expensive: " + gallery.mostExpensive().getTitle());
        System.out.println("Works by Van Gogh: " + gallery.countByArtist(vanGogh));

        System.out.println();
        System.out.println("--- Comparing ---");
        System.out.println("Starry Night more expensive than Sunflowers? " + a1.isMoreExpensiveThan(a2));
        System.out.println("Impression older than Sunflowers? " + a3.isOlderThan(a2));
        System.out.println("Monet older than Van Gogh? " + monet.isOlderThan(vanGogh));

        Artist vanGoghCopy = new Artist("Vincent van Gogh", "Netherlands", 1853);
        System.out.println("vanGogh == vanGoghCopy ? " + (vanGogh == vanGoghCopy));
        System.out.println("vanGogh.equals(vanGoghCopy) ? " + vanGogh.equals(vanGoghCopy));

        System.out.println();
        System.out.println("--- Setters ---");
        a2.setPrice(90_000_000);
        System.out.println("New price of Sunflowers: $" + String.format("%,.2f", a2.getPrice()));

        try {
            a2.setPrice(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println();
        gallery.removeArtwork(a3.getId());
        gallery.printExhibition();
        System.out.println("Impression still on display? " + a3.isOnDisplay());
    }
}
