package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

/**
 * Abstract base screen for all "Add item to store" screens.
 * Subclasses must implement buildForm() to add their own input fields.
 */
public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected Cart  cart;

    // Common fields every media type shares
    protected JTextField tfTitle    = new JTextField(20);
    protected JTextField tfCategory = new JTextField(20);
    protected JTextField tfCost     = new JTextField(10);

    private JPanel formPanel = new JPanel(new GridBagLayout());

    public AddItemToStoreScreen(Store store, Cart cart, String title) {
        this.store = store;
        this.cart  = cart;

        setTitle(title);
        setSize(420, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));

        // ---- top menu bar (same as StoreScreen) ----
        cp.add(createMenuBar(), BorderLayout.NORTH);

        // ---- form area ----
        buildForm(formPanel);
        JScrollPane scroll = new JScrollPane(formPanel);
        cp.add(scroll, BorderLayout.CENTER);

        // ---- bottom button row ----
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAdd = new JButton("Add to Store");
        btnAdd.addActionListener(e -> handleAdd());
        JButton btnBack = new JButton("Back to Store");
        btnBack.addActionListener(e -> {
            dispose();
            new StoreScreen(store, cart);
        });
        btnRow.add(btnAdd);
        btnRow.add(btnBack);
        cp.add(btnRow, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ---------------------------------------------------------------- helpers
    /** Add a labelled row to the GridBag form */
    protected int addRow(JPanel panel, GridBagConstraints gbc, int row,
                         String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(6, 6, 6, 4);
        panel.add(new JLabel(label + ":"), gbc);

        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 6);
        panel.add(field, gbc);
        return row + 1;
    }

    /** Add shared Title / Category / Cost rows and return next row index */
    protected int addCommonRows(JPanel panel, GridBagConstraints gbc, int startRow) {
        int row = startRow;
        row = addRow(panel, gbc, row, "Title",    tfTitle);
        row = addRow(panel, gbc, row, "Category", tfCategory);
        row = addRow(panel, gbc, row, "Cost ($)", tfCost);
        return row;
    }

    private JMenuBar createMenuBar() {
        JMenu menu = new JMenu("Options");
        JMenu smUpdateStore = new JMenu("Update Store");
        smUpdateStore.add(new JMenuItem("Add Book"));
        smUpdateStore.add(new JMenuItem("Add CD"));
        smUpdateStore.add(new JMenuItem("Add DVD"));
        menu.add(smUpdateStore);
        menu.add(new JMenuItem("View store"));
        menu.add(new JMenuItem("View cart"));
        JMenuBar bar = new JMenuBar();
        bar.setLayout(new FlowLayout(FlowLayout.LEFT));
        bar.add(menu);
        return bar;
    }

    // ------------------------------------------------------- abstract methods
    /** Subclasses populate formPanel with their specific fields. */
    protected abstract void buildForm(JPanel panel);

    /** Subclasses read fields and add the media object to the store. */
    protected abstract void handleAdd();
}
