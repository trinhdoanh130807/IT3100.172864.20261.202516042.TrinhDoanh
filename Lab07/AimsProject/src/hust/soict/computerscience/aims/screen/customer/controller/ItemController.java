package hust.soict.computerscience.aims.screen.customer.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;

public class ItemController {

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    @FXML
    private Label lblCost;

    @FXML
    private Label lblTitle;

    private Cart cart;
    private Media media;

    public ItemController(Cart cart) {
        this.cart = cart;
    }

    public void setData(Media media) {
        this.media = media;
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");
        if (media instanceof Playable) {
            btnPlay.setVisible(true);
            btnPlay.setManaged(true);
        } else {
            btnPlay.setVisible(false);
            btnPlay.setManaged(false);
        }
    }

    @FXML
    void btnAddToCartClicked(ActionEvent event) {
        if (cart.getItemsOrdered().contains(media)) {
            showAlert(AlertType.WARNING, "Already in Cart",
                    "The media \"" + media.getTitle() + "\" is already in your cart.");
            return;
        }
        try {
            cart.addMedia(media);
            showAlert(AlertType.INFORMATION, "Added to Cart",
                    "Added \"" + media.getTitle() + "\" to your cart.");
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
            showAlert(AlertType.ERROR, "Cart Limit Exceeded", e.getMessage());
        }
    }

    @FXML
    void btnPlayClicked(ActionEvent event) {
        playMediaWithDialog(media);
    }

    static void playMediaWithDialog(Media media) {
        if (!(media instanceof Playable)) {
            return;
        }
        try {
            ((Playable) media).play();
            showAlert(AlertType.INFORMATION, "Playing Media", buildPlayMessage(media));
        } catch (PlayerException e) {
            System.err.println(e.getMessage());
            System.err.println(e.toString());
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Illegal Media Length", e.getMessage());
        }
    }

    private static String buildPlayMessage(Media media) {
        StringBuilder sb = new StringBuilder();
        if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc dvd = (DigitalVideoDisc) media;
            sb.append("Playing DVD: ").append(dvd.getTitle()).append("\n");
            if (dvd.getDirector() != null && !dvd.getDirector().isEmpty()) {
                sb.append("Director: ").append(dvd.getDirector()).append("\n");
            }
            sb.append("Length: ").append(dvd.getLength()).append(" minutes");
        } else if (media instanceof CompactDisc) {
            CompactDisc cd = (CompactDisc) media;
            sb.append("Playing CD: ").append(cd.getTitle()).append("\n");
            if (cd.getArtist() != null && !cd.getArtist().isEmpty()) {
                sb.append("Artist: ").append(cd.getArtist()).append("\n");
            }
            sb.append("Length: ").append(cd.getLength()).append(" minutes\n\nTracks:\n");
            for (Track track : cd.getTracks()) {
                sb.append("- ").append(track.getTitle())
                  .append(" (").append(track.getLength()).append(" min)\n");
            }
        } else {
            sb.append("Playing: ").append(media.getTitle());
        }
        return sb.toString();
    }

    private static void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
