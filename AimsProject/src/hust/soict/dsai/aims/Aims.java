package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.screen.StoreScreen;
import hust.soict.dsai.aims.store.Store;
import javafx.application.Platform;

/**
 * Entry point for the AIMS GUI application.
 * Seeds the store with sample data, then opens the StoreScreen.
 */
public class Aims {
    public static void main(String[] args) {
        // Required so JFXPanel (used in CartScreen) can init without a full JavaFX Application
        Platform.startup(() -> {});

        Store store = new Store();
        Cart  cart  = new Cart();

        // --- seed sample data ---
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Inception", "Sci-Fi", "Christopher Nolan", 148, 76.0f);
        DigitalVideoDisc dvd5 = new DigitalVideoDisc("The Matrix", "Action", "Wachowskis", 136, 43.0f);

        Book book2 = new Book("Clean Code", "Technology", 61.0f);
        book2.addAuthor("Robert C. Martin");

        Book book7 = new Book("Design Patterns", "Technology", 24.0f);
        Book book8 = new Book("Effective Java", "Technology", 78.0f);

        CompactDisc cd3  = new CompactDisc("Abbey Road",   "Rock",  "The Beatles", 59.0f);
        CompactDisc cd4  = new CompactDisc("Dark Side",    "Rock",  "Pink Floyd",  38.0f);
        CompactDisc cd6  = new CompactDisc("Thriller",     "Pop",   "Michael Jackson", 95.0f);
        CompactDisc cd9  = new CompactDisc("Back in Black","Rock",  "AC/DC",       95.0f);

        // Add tracks so CDs can be played
        cd3.addTrack(new Track("Come Together", 259));
        cd3.addTrack(new Track("Something", 182));
        cd4.addTrack(new Track("Money", 382));
        cd6.addTrack(new Track("Thriller", 358));
        cd9.addTrack(new Track("Hell's Bells", 312));

        store.addMedia(dvd1);
        store.addMedia(book2);
        store.addMedia(cd3);
        store.addMedia(cd4);
        store.addMedia(dvd5);
        store.addMedia(cd6);
        store.addMedia(book7);
        store.addMedia(book8);
        store.addMedia(cd9);

        // Pre-populate cart for testing
        try {
            cart.addMedia(dvd1);
            cart.addMedia(book2);
            cart.addMedia(cd3);
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
        }

        // Launch GUI on Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> new StoreScreen(store, cart));
    }
}
