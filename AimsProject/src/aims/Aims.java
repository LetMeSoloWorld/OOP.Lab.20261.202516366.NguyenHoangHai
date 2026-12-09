package aims;

import java.util.Collections;
import java.util.Scanner;

import javax.naming.LimitExceededException;
import javax.swing.JOptionPane;

import aims.cart.Cart;
import aims.exception.PlayerException;
import aims.media.*;
import aims.store.Store;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu để test nhanh
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new Book(2, "Clean Code", "IT", 29.99f));
        CompactDisc cd = new CompactDisc(3, "Greatest Hits", "Pop", 15.5f, "Various", "Queen");
        cd.addTrack(new Track("Bohemian Rhapsody", 355));
        store.addMedia(cd);

        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> viewStore();
                case 2 -> updateStore();
                case 3 -> seeCurrentCart();
                case 0 -> System.out.println("Goodbye!");
            }
        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("AIMS:\n--------------------------------\n1. View store\n2. Update store\n3. See current cart\n0. Exit\n--------------------------------\nPlease choose a number: 0-1-2-3");
    }

    public static void viewStore() {
        for (Media m : store.getItemsInStore()) System.out.println(m);
        int choice;
        do {
            System.out.println("Options:\n--------------------------------\n1. See a media's details\n2. Add a media to cart\n3. Play a media\n4. See current cart\n0. Back\n--------------------------------");
            choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                System.out.print("Enter title: ");
                Media m = store.findByTitle(sc.nextLine());
                if (m != null) { System.out.println(m); mediaDetailsMenu(m); }
                else System.out.println("Not found!");
            } else if (choice == 2) {
                System.out.print("Enter title: ");
                Media m = store.findByTitle(sc.nextLine());
                if (m != null) {
                    try {
                        cart.addMedia(m);
                    } catch (LimitExceededException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                    }
                }
                else System.out.println("Not found!");
            } else if (choice == 3) {
                System.out.print("Enter title: ");
                Media m = store.findByTitle(sc.nextLine());
                if (m instanceof Playable p) {
                    try {
                        p.play();
                    } catch  (PlayerException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                    }
                } 
                else System.out.println("Cannot play this media!");
            } else if (choice == 4) {
                seeCurrentCart();
            }
        } while (choice != 0);
    }

    public static void mediaDetailsMenu(Media m) {
        System.out.println("Options:\n1. Add to cart\n" + (m instanceof Playable ? "2. Play\n" : "") + "0. Back");
        int c = Integer.parseInt(sc.nextLine());
        if (c == 1) try {
            cart.addMedia(m);
        } catch (LimitExceededException e)  {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        else if (c == 2 && m instanceof Playable p) try {
            p.play();
        } catch (PlayerException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static void updateStore() {
        System.out.println("1. Add a DVD to store\n2. Remove media from store\n0. Back");
        int c = Integer.parseInt(sc.nextLine());
        if (c == 1) {
            System.out.print("Title: "); String t = sc.nextLine();
            System.out.print("Category: "); String cat = sc.nextLine();
            System.out.print("Cost: "); float cost = Float.parseFloat(sc.nextLine());
            store.addMedia(new DigitalVideoDisc(cat, t, cost));
        } else if (c == 2) {
            System.out.print("Title to remove: ");
            Media m = store.findByTitle(sc.nextLine());
            if (m != null) store.removeMedia(m);
        }
    }

    public static void seeCurrentCart() {
        cart.print();
        int choice;
        do {
            System.out.println("Options:\n--------------------------------\n1. Filter medias in cart\n2. Sort medias in cart\n3. Remove media from cart\n4. Play a media\n5. Place order\n0. Back\n--------------------------------");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.println("1. By ID | 2. By Title");
                    int f = Integer.parseInt(sc.nextLine());
                    if (f == 1) { System.out.print("ID: "); cart.searchById(Integer.parseInt(sc.nextLine())); }
                    else { System.out.print("Title: "); cart.searchByTitle(sc.nextLine()); }
                }
                case 2 -> {
                    System.out.println("1. By Title | 2. By Cost");
                    int s = Integer.parseInt(sc.nextLine());
                    Collections.sort(cart.getItemsOrdered(), s == 1 ? Media.COMPARE_BY_TITLE_COST : Media.COMPARE_BY_COST_TITLE);
                    cart.print();
                }
                case 3 -> {
                    System.out.print("Title to remove: ");
                    Media m = cart.findByTitle(sc.nextLine());
                    if (m != null) cart.removeMedia(m);
                }
                case 4 -> {
                    System.out.print("Title to play: ");
                    Media m = cart.findByTitle(sc.nextLine());
                    if (m instanceof Playable p) try {
                        p.play();
                    } catch (PlayerException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                    }
                    else System.out.println("Cannot play!");
                }
                case 5 -> {
                    System.out.println("Order created successfully!");
                    cart.emptyCart();
                }
            }
        } while (choice != 0);
    }
}