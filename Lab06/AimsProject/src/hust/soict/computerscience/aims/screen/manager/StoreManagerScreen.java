package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class StoreManagerScreen extends JFrame {
    private Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Store");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    JMenuBar createMenuBar() {
        JMenu menu = new JMenu("Options");
        MenuItemListener menuListener = new MenuItemListener();

        JMenuItem viewStoreItem = new JMenuItem("View store");
        viewStoreItem.addActionListener(menuListener);
        menu.add(viewStoreItem);

        JMenu smUpdateStore = new JMenu("Update Store");
        JMenuItem addBookItem = new JMenuItem("Add Book");
        addBookItem.addActionListener(menuListener);
        JMenuItem addCDItem = new JMenuItem("Add CD");
        addCDItem.addActionListener(menuListener);
        JMenuItem addDVDItem = new JMenuItem("Add DVD");
        addDVDItem.addActionListener(menuListener);

        smUpdateStore.add(addBookItem);
        smUpdateStore.add(addCDItem);
        smUpdateStore.add(addDVDItem);
        menu.add(smUpdateStore);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);

        return menuBar;
    }

    JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        header.add(Box.createRigidArea(new Dimension(10, 10)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(10, 10)));

        return header;
    }

    JScrollPane createCenter() {
        JPanel center = new JPanel();
        ArrayList<Media> mediaInStore = store.getItemsInStore();
        int rows = Math.max(3, (mediaInStore.size() + 2) / 3);
        center.setLayout(new GridLayout(rows, 3, 2, 2));

        for (int i = 0; i < mediaInStore.size(); i++) {
            MediaStore cell = new MediaStore(mediaInStore.get(i));
            center.add(cell);
        }

        JScrollPane scrollPane = new JScrollPane(center);
        scrollPane.setBorder(null);
        return scrollPane;
    }

    private class MenuItemListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            if (command.equals("View store")) {
                new StoreManagerScreen(store);
                dispose();
            } else if (command.equals("Add Book")) {
                new AddBookToStoreScreen(store);
                dispose();
            } else if (command.equals("Add CD")) {
                new AddCompactDiscToStoreScreen(store);
                dispose();
            } else if (command.equals("Add DVD")) {
                new AddDigitalVideoDiscToStoreScreen(store);
                dispose();
            }
        }
    }

    public static void main(String[] args) {
        Store store = new Store();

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

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(dvd4);
        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(book1);
        store.addMedia(book2);
        store.addMedia(book3);

        SwingUtilities.invokeLater(() -> new StoreManagerScreen(store));
    }
}
