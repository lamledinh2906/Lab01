package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddBookToStoreScreen extends AddItemToStoreScreen {

    private JTextField tfAuthors = new JTextField(20);

    public AddBookToStoreScreen(Store store, Cart cart) {
        super(store, cart, "Add Book to Store");
    }

    @Override
    protected void buildForm(JPanel panel) {
        GridBagConstraints gbc = new GridBagConstraints();
        int row = addCommonRows(panel, gbc, 0);
        addRow(panel, gbc, row, "Authors (comma-separated)", tfAuthors);
    }

    @Override
    protected void handleAdd() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            float  cost     = Float.parseFloat(tfCost.getText().trim());

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Book book = new Book(title, category, cost);
            String authors = tfAuthors.getText().trim();
            if (!authors.isEmpty()) {
                for (String a : authors.split(",")) {
                    book.addAuthor(a.trim());
                }
            }

            store.addMedia(book);
            JOptionPane.showMessageDialog(this,
                    "Book \"" + title + "\" added to store!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new StoreScreen(store, cart);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid number.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
