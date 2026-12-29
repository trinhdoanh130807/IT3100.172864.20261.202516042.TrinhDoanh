package hust.soict.computerscience.aims.screen.manager;

import java.awt.GridBagConstraints;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfAuthors;

    public AddBookToStoreScreen(Store store) {
        super(store);
        buildScreen();
    }

    @Override
    protected String getScreenTitle() {
        return "Add Book";
    }

    @Override
    protected void addSpecificFields(JPanel formPanel, GridBagConstraints gbc, int startRow) {
        tfAuthors = new JTextField(30);
        addFormField(formPanel, gbc, startRow, "Authors (comma-separated):", tfAuthors);
    }

    @Override
    protected Media createMedia() {
        String title = tfTitle.getText().trim();
        String category = tfCategory.getText().trim();
        float cost = Float.parseFloat(tfCost.getText().trim());
        int id = store.getItemsInStore().size() + 1;

        Book book = new Book(id, title, category, cost);
        String authorsInput = tfAuthors.getText().trim();
        if (!authorsInput.isEmpty()) {
            for (String author : authorsInput.split(",")) {
                String trimmedAuthor = author.trim();
                if (!trimmedAuthor.isEmpty()) {
                    book.addAuthor(trimmedAuthor);
                }
            }
        }
        return book;
    }

    @Override
    protected void clearFields() {
        clearCommonFields();
        tfAuthors.setText("");
    }
}
