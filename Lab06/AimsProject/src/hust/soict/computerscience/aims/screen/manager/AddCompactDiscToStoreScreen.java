package hust.soict.computerscience.aims.screen.manager;

import java.awt.GridBagConstraints;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfArtist;
    private JTextField tfDirector;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        buildScreen();
    }

    @Override
    protected String getScreenTitle() {
        return "Add CD";
    }

    @Override
    protected void addSpecificFields(JPanel formPanel, GridBagConstraints gbc, int startRow) {
        tfArtist = new JTextField(30);
        tfDirector = new JTextField(30);
        addFormField(formPanel, gbc, startRow, "Artist:", tfArtist);
        addFormField(formPanel, gbc, startRow + 1, "Director:", tfDirector);
    }

    @Override
    protected Media createMedia() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        float cost = Float.parseFloat(tfCost.getText().trim());
        String artist = tfArtist.getText().trim();
        String director = tfDirector.getText().trim();
        int id = store.getItemsInStore().size() + 1;

        return new CompactDisc(id, title, category, artist, director, cost);
    }

    @Override
    protected void clearFields() {
        clearCommonFields();
        tfArtist.setText("");
        tfDirector.setText("");
    }
}
