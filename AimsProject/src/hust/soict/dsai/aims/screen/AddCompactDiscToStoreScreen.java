package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {

    private JTextField tfArtist = new JTextField(20);

    public AddCompactDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart, "Add CD to Store");
    }

    @Override
    protected void buildForm(JPanel panel) {
        GridBagConstraints gbc = new GridBagConstraints();
        int row = addCommonRows(panel, gbc, 0);
        addRow(panel, gbc, row, "Artist", tfArtist);
    }

    @Override
    protected void handleAdd() {
        try {
            String title    = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            float  cost     = Float.parseFloat(tfCost.getText().trim());
            String artist   = tfArtist.getText().trim();

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            CompactDisc cd = new CompactDisc(title, category, artist, cost);
            store.addMedia(cd);
            JOptionPane.showMessageDialog(this,
                    "CD \"" + title + "\" added to store!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new StoreScreen(store, cart);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid number.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
