package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.exception.NegativeCostException;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected JTextField tfTitle;
    protected JTextField tfCategory;
    protected JTextField tfCost;

    public AddItemToStoreScreen(Store store) {
        this.store = store;
    }

    protected void buildScreen() {
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);
        cp.add(createSouth(), BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(getScreenTitle());
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    protected JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    protected JMenuBar createMenuBar() {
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

    protected JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        JLabel subtitle = new JLabel("  -  " + getScreenTitle());
        subtitle.setFont(new Font(subtitle.getFont().getName(), Font.PLAIN, 28));
        subtitle.setForeground(Color.DARK_GRAY);

        header.add(Box.createRigidArea(new Dimension(10, 10)));
        header.add(title);
        header.add(subtitle);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(10, 10)));

        return header;
    }

    protected JPanel createCenter() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        tfTitle = new JTextField(30);
        tfCategory = new JTextField(30);
        tfCost = new JTextField(30);

        addFormField(formPanel, gbc, 0, "Title:", tfTitle);
        addFormField(formPanel, gbc, 1, "Category:", tfCategory);
        addFormField(formPanel, gbc, 2, "Cost ($):", tfCost);
        addSpecificFields(formPanel, gbc, 3);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.add(formPanel);
        return wrapper;
    }

    protected void addFormField(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font(label.getFont().getName(), Font.PLAIN, 16));
        field.setFont(new Font(field.getFont().getName(), Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.0;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(field, gbc);
    }

    protected JPanel createSouth() {
        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JButton addButton = new JButton("Add");
        addButton.setFont(new Font(addButton.getFont().getName(), Font.PLAIN, 16));
        addButton.setPreferredSize(new Dimension(120, 38));
        addButton.addActionListener(e -> handleAddItem());

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font(clearButton.getFont().getName(), Font.PLAIN, 16));
        clearButton.setPreferredSize(new Dimension(120, 38));
        clearButton.addActionListener(e -> clearFields());

        south.add(addButton);
        south.add(clearButton);
        return south;
    }

    private void handleAddItem() {
        Media item;
        try {
            item = createMedia();
        } catch (NumberFormatException | NegativeCostException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid input: " + e.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (item == null) {
            return;
        }
        if (store.getItemsInStore().contains(item)) {
            JOptionPane.showMessageDialog(
                    this,
                    "The media \"" + item.getTitle() + "\" is already in the store.",
                    "Duplicate Media",
                    JOptionPane.WARNING_MESSAGE);
        } else {
            store.addMedia(item);
            JOptionPane.showMessageDialog(
                    this,
                    "Added \"" + item.getTitle() + "\" to the store.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        }
    }

    protected void clearCommonFields() {
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
    }

    protected abstract String getScreenTitle();

    protected abstract void addSpecificFields(JPanel formPanel, GridBagConstraints gbc, int startRow);

    protected abstract Media createMedia();

    protected abstract void clearFields();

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
}
