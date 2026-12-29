package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        try {
            DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
            cart.addMedia(dvd1);

            DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
            cart.addMedia(dvd2);

            DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
            cart.addMedia(dvd3);
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }

        cart.print();

        System.out.println("\nSearch by ID");
        cart.searchById(2);   
        cart.searchById(10);  

        System.out.println("\nSearch by Title");
        cart.searchByTitle("Lion");     
        cart.searchByTitle("Avatar");  
    }
}