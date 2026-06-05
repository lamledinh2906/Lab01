package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media m) {
        itemsInStore.add(m);
        System.out.println("\"" + m.getTitle() + "\" has been added to store.");
    }

    public void removeMedia(Media m) {
        if (itemsInStore.contains(m)) {
            itemsInStore.remove(m);
            System.out.println("\"" + m.getTitle() + "\" has been removed from store.");
        } else {
            System.err.println("\"" + m.getTitle() + "\" is not in the store.");
        }
    }

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }

    public void print() {
        System.out.println("***********************STORE***********************");
        System.out.printf("%-4s %-30s %-15s %-10s%n", "No.", "Title", "Category", "Cost");
        System.out.println("---------------------------------------------------");
        for (int i = 0; i < itemsInStore.size(); i++) {
            Media m = itemsInStore.get(i);
            System.out.printf("%-4d %-30s %-15s %-10.2f%n",
                    i + 1, m.getTitle(), m.getCategory(), m.getCost());
        }
        System.out.println("***************************************************");
    }
}
