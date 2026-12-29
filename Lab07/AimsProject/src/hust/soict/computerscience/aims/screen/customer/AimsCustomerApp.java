package hust.soict.computerscience.aims.screen.customer;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;
import hust.soict.computerscience.aims.store.Store;

public class AimsCustomerApp extends Application {

    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String STORE_FXML_FILE_PATH = "/hust/soict/computerscience/aims/screen/customer/view/Store.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
        ViewStoreController viewStoreController = new ViewStoreController(store, cart);
        fxmlLoader.setController(viewStoreController);
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static Store createSampleStore() {
        Store sampleStore = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Harry Potter and the Philosopher's Stone (2001)", "Fantasy", "Chris Columbus", 152, 3.0f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Harry Potter and the Chamber of Secrets (2002)", "Fantasy", "Chris Columbus", 161, 3.5f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Harry Potter and the Prisoner of Azkaban (2004)", "Fantasy", "Alfonso Cuaron", 142, 5.0f);
        DigitalVideoDisc dvd4 = new DigitalVideoDisc("Harry Potter and the Goblet of Fire (2005)", "Fantasy", "Mike Newell", 157, 4.5f);

        CompactDisc cd1 = new CompactDisc(5, "Fetch the Bolt Cutters", "Art Pop", "Fiona Apple", "Fiona Apple", 10.39f);
        cd1.addTrack(new Track("I Want You to Love Me", 4));
        cd1.addTrack(new Track("Shameika", 4));

        CompactDisc cd2 = new CompactDisc(6, "Future Nostalgia", "Pop", "Dua Lipa", "Dua Lipa", 9.6f);
        cd2.addTrack(new Track("Don't Start Now", 3));
        cd2.addTrack(new Track("Levitating", 3));

        Book book1 = new Book(7, "The Hunger Games", "Sci-Fi", 5.5f);
        book1.addAuthor("Suzanne Collins");

        Book book2 = new Book(8, "Catching Fire", "Sci-Fi", 4.9f);
        book2.addAuthor("Suzanne Collins");

        Book book3 = new Book(9, "Mockingjay", "Sci-Fi", 5.1f);
        book3.addAuthor("Suzanne Collins");

        sampleStore.addMedia(dvd1);
        sampleStore.addMedia(dvd2);
        sampleStore.addMedia(dvd3);
        sampleStore.addMedia(dvd4);
        sampleStore.addMedia(cd1);
        sampleStore.addMedia(cd2);
        sampleStore.addMedia(book1);
        sampleStore.addMedia(book2);
        sampleStore.addMedia(book3);

        return sampleStore;
    }

    public static void main(String[] args) {
        store = createSampleStore();
        cart = new Cart();
        launch(args);
    }
}
