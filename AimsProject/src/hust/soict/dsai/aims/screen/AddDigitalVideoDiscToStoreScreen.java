package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {

    private JTextField tfDirector = new JTextField(20);
    private JTextField tfLength   = new JTextField(10);

    public AddDigitalVideoDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart, "Add DVD to Store");
    }

    @Override
    protected void buildForm(JPanel panel) {
        GridBagConstraints gbc = new GridBagConstraints();
        int row = addCommonRows(panel, gbc, 0);
        row = addRow(panel, gbc, row, "Director", tfDirector);
        addRow(panel, gbc, row, "Length (min)", tfLength);
    }

    @Override
    protected void handleAdd() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            float  cost     = Float.parseFloat(tfCost.getText().trim());
            String director = tfDirector.getText().trim();
            int    length   = tfLength.getText().trim().isEmpty()
                              ? 0 : Integer.parseInt(tfLength.getText().trim());

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);
            JOptionPane.showMessageDialog(this,
                    "DVD \"" + title + "\" added to store!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new StoreScreen(store, cart);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost / Length must be valid numbers.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
