package hust.soict.computerscience.aims;

import java.util.Scanner;
import javax.swing.JOptionPane;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.exception.NegativeCostException;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initStoreData();

        int choice;
        do {
            showMenu();
            choice = getIntInput();
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    seeCurrentCart();
                    break;
                case 0:
                    System.out.println("Exiting AIMS. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose 0-1-2-3.");
            }
        } while (choice != 0);
        
        scanner.close();
    }

    private static void initStoreData() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        Book book1 = new Book(3, "Clean Code", "Programming", 35.50f);
        book1.addAuthor("Robert C. Martin");
        CompactDisc cd1 = new CompactDisc(4, "Thriller", "Pop", "Michael Jackson", "Quincy Jones", 29.99f);
        cd1.addTrack(new Track("Beat It", 4));
        cd1.addTrack(new Track("Billie Jean", 5));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book1);
        store.addMedia(cd1);
    }

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        int choice;
        do {
            store.print();
            storeMenu();
            choice = getIntInput();
            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaToCartFromStore();
                    break;
                case 3:
                    playMediaFromStore();
                    break;
                case 4:
                    seeCurrentCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void seeMediaDetails() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found in store!");
            return;
        }
        System.out.println(media.toString());
        int choice;
        do {
            mediaDetailsMenu();
            choice = getIntInput();
            switch (choice) {
                case 1:
                    try {
                        cart.addMedia(media);
                    } catch (LimitExceededException e) {
                        handleException("Cart Limit Exceeded", e);
                    }
                    break;
                case 2:
                    if (media instanceof Playable) {
                        try {
                            ((Playable) media).play();
                        } catch (PlayerException e) {
                            handleException("Illegal Media Length", e);
                        }
                    } else {
                        System.out.println("This media cannot be played!");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void addMediaToCartFromStore() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);
        if (media != null) {
            try {
                cart.addMedia(media);
                System.out.println("Current number of items in cart: " + cart.getItemsOrdered().size());
            } catch (LimitExceededException e) {
                handleException("Cart Limit Exceeded", e);
            }
        } else {
            System.out.println("Media not found in store!");
        }
    }

    private static void playMediaFromStore() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found in store!");
        } else if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException e) {
                handleException("Illegal Media Length", e);
            }
        } else {
            System.out.println("This media cannot be played!");
        }
    }

    private static void updateStore() {
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        int choice = getIntInput();
        if (choice == 1) {
            System.out.println("Choose media type (1. DVD | 2. Book | 3. CD): ");
            int type = getIntInput();
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            try {
                System.out.print("Enter cost: ");
                float cost = Float.parseFloat(scanner.nextLine());

                if (type == 1) {
                    System.out.print("Enter director: ");
                    String director = scanner.nextLine();
                    System.out.print("Enter length: ");
                    int length = getIntInput();
                    store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
                } else if (type == 2) {
                    Book book = new Book(title, category, cost);
                    System.out.print("Enter author name: ");
                    book.addAuthor(scanner.nextLine());
                    store.addMedia(book);
                } else if (type == 3) {
                    System.out.print("Enter artist: ");
                    String artist = scanner.nextLine();
                    System.out.print("Enter director: ");
                    String director = scanner.nextLine();
                    store.addMedia(new CompactDisc(title, category, artist, director, cost));
                }
            } catch (NumberFormatException | NegativeCostException e) {
                handleException("Invalid Input", e);
            }
        } else if (choice == 2) {
            System.out.print("Enter title of media to remove: ");
            String title = scanner.nextLine();
            Media media = store.searchByTitle(title);
            if (media != null) {
                store.removeMedia(media);
            } else {
                System.out.println("Media not found in store!");
            }
        }
    }

    private static void seeCurrentCart() {
        int choice;
        do {
            cart.print();
            cartMenu();
            choice = getIntInput();
            switch (choice) {
                case 1:
                    System.out.println("Filter by: 1. ID | 2. Title");
                    int filterOpt = getIntInput();
                    if (filterOpt == 1) {
                        System.out.print("Enter ID: ");
                        cart.searchById(getIntInput());
                    } else if (filterOpt == 2) {
                        System.out.print("Enter Title: ");
                        cart.searchByTitle(scanner.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("Sort by: 1. Title | 2. Cost");
                    int sortOpt = getIntInput();
                    if (sortOpt == 1) {
                        cart.sortByTitle();
                        System.out.println("Cart sorted by title!");
                    } else if (sortOpt == 2) {
                        cart.sortByCost();
                        System.out.println("Cart sorted by cost!");
                    }
                    break;
                case 3:
                    System.out.print("Enter title of media to remove from cart: ");
                    Media toRemove = cart.searchMediaByTitle(scanner.nextLine());
                    if (toRemove != null) {
                        cart.removeMedia(toRemove);
                    } else {
                        System.out.println("Media not found in cart!");
                    }
                    break;
                case 4:
                    System.out.print("Enter title of media to play: ");
                    Media toPlay = cart.searchMediaByTitle(scanner.nextLine());
                    if (toPlay instanceof Playable) {
                        try {
                            ((Playable) toPlay).play();
                        } catch (PlayerException e) {
                            handleException("Illegal Media Length", e);
                        }
                    } else {
                        System.out.println("Media not found or cannot be played!");
                    }
                    break;
                case 5:
                    System.out.println("An order has been created! Your cart is now empty.");
                    cart.clear();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0 && choice != 5);
    }

    private static void handleException(String title, Exception e) {
        System.err.println(e.getMessage());
        System.err.println(e.toString());
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, e.getMessage(), title, JOptionPane.ERROR_MESSAGE);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}