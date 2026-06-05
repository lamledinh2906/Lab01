package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public void addMedia(Media m) throws LimitExceededException {
        if (itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
            itemsOrdered.add(m);
            System.out.println("\"" + m.getTitle() + "\" has been added to cart.");
        } else {
            throw new LimitExceededException("ERROR: The number of media has reached its limit: "
                    + MAX_NUMBERS_ORDERED);
        }
    }

    public void removeMedia(Media m) {
        if (itemsOrdered.contains(m)) {
            itemsOrdered.remove(m);
            System.out.println("\"" + m.getTitle() + "\" has been removed from cart.");
        } else {
            System.err.println("\"" + m.getTitle() + "\" is not in the cart.");
        }
    }

    public float totalCost() {
        float total = 0f;
        for (Media m : itemsOrdered) {
            total += m.getCost();
        }
        return total;
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.printf("%-4s %-30s %-15s %-10s%n", "No.", "Title", "Category", "Cost");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            Media m = itemsOrdered.get(i);
            System.out.printf("%-4d %-30s %-15s %-10.2f%n",
                    i + 1, m.getTitle(), m.getCategory(), m.getCost());
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Total cost: %.2f $%n", totalCost());
        System.out.println("**************************************************");
    }
}
