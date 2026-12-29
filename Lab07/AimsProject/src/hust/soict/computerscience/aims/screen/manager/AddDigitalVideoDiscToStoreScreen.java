package hust.soict.computerscience.aims.screen.manager;

import java.awt.GridBagConstraints;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        buildScreen();
    }

    @Override
    protected String getScreenTitle() {
        return "Add DVD";
    }

    @Override
    protected void addSpecificFields(JPanel formPanel, GridBagConstraints gbc, int startRow) {
        tfDirector = new JTextField(30);
        tfLength = new JTextField(30);
        addFormField(formPanel, gbc, startRow, "Director:", tfDirector);
        addFormField(formPanel, gbc, startRow + 1, "Length (minutes):", tfLength);
    }

    @Override
    protected Media createMedia() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        float cost = Float.parseFloat(tfCost.getText().trim());
        String director = tfDirector.getText().trim();
        int length = Integer.parseInt(tfLength.getText().trim());

        return new DigitalVideoDisc(title, category, director, length, cost);
    }

    @Override
    protected void clearFields() {
        clearCommonFields();
        tfDirector.setText("");
        tfLength.setText("");
    }
}
