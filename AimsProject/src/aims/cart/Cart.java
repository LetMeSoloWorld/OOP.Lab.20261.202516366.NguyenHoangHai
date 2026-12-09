package aims.cart;

import aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public void addMedia(Media media) throws javax.naming.LimitExceededException {
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new javax.naming.LimitExceededException(
                "ERROR: The number of media has reached its limit");
        } else if (itemsOrdered.contains(media)) {
            System.out.println("Item already in cart: " + media.getTitle());
        } else {
            itemsOrdered.add(media);
            System.out.println("Added to cart: " + media.getTitle());
        }
    }

    public void removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("Removed from cart: " + media.getTitle());
        } else {
            System.out.println("Item not found in cart!");
        }
    }

    public float totalCost() {
        float total = 0;
        for (Media m : itemsOrdered) total += m.getCost();
        return total;
    }

    public void print() {
        System.out.println("***********************CART***********************");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total cost: " + totalCost() + " $");
        System.out.println("***************************************************");
    }

    public void searchById(int id) {
        for (Media m : itemsOrdered) {
            if (m.getId() == id) { System.out.println(m); return; }
        }
        System.out.println("No item found with ID: " + id);
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Media m : itemsOrdered) {
            if (m.isMatch(title)) { System.out.println(m); found = true; }
        }
        if (!found) System.out.println("No item found with title: " + title);
    }

    public Media findByTitle(String title) {
        for (Media m : itemsOrdered) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    public ObservableList<Media> getItemsOrdered() { return itemsOrdered; }
    public void emptyCart() { itemsOrdered.clear(); }
}