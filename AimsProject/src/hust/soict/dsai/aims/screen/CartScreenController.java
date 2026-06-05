package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Controller for cart.fxml.
 * Populated via FXMLLoader; initialize() is called after @FXML fields are injected.
 */
public class CartScreenController {

    private Cart cart;

    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, String> colMediaTitle;
    @FXML private TableColumn<Media, String> colMediaCategory;
    @FXML private TableColumn<Media, Float>  colMediaCost;

    @FXML private Button btnPlay;
    @FXML private Button btnRemove;

    @FXML private Label  lblTotalCost;
    @FXML private TextField tfFilter;
    @FXML private RadioButton radioBtnFilterId;
    @FXML private RadioButton radioBtnFilterTitle;

    public CartScreenController(Cart cart) {
        this.cart = cart;
    }

    @FXML
    private void initialize() {
        // Bind columns to Media properties via reflection-based factory
        colMediaTitle.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("title"));
        colMediaCategory.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("cost"));

        // Load data
        tblMedia.setItems(cart.getItemsOrdered());

        // Update total cost label whenever list changes
        cart.getItemsOrdered().addListener(
                (javafx.collections.ListChangeListener<Media>) c -> updateTotalCost());
        updateTotalCost();

        // Buttons invisible until a row is selected
        btnPlay.setVisible(false);
        btnRemove.setVisible(false);

        // Listen for row selection
        tblMedia.getSelectionModel().selectedItemProperty()
                .addListener(new ChangeListener<Media>() {
                    @Override
                    public void changed(ObservableValue<? extends Media> observable,
                            Media oldValue, Media newValue) {
                        if (newValue != null) updateButtonBar(newValue);
                    }
                });

        // Filter listener
        if (tfFilter != null) {
            tfFilter.textProperty().addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observable,
                        String oldValue, String newValue) {
                    showFilteredMedia(newValue);
                }
            });
        }
    }

    private void updateTotalCost() {
        if (lblTotalCost != null) {
            lblTotalCost.setText(String.format("%.2f $", cart.totalCost()));
        }
    }

    void updateButtonBar(Media media) {
        btnRemove.setVisible(true);
        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false);
        }
    }

    @FXML
    void btnRemovePressed(ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) {
            cart.removeMedia(media);
            btnPlay.setVisible(false);
            btnRemove.setVisible(false);
        }
    }

    @FXML
    void btnPlayPressed(ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
                showAlert(Alert.AlertType.INFORMATION,
                        "Playing", "Now playing: " + media.getTitle());
            } catch (PlayerException e) {
                showAlert(Alert.AlertType.ERROR, "Player Error", e.getMessage());
            }
        }
    }

    @FXML
    void btnPlaceOrderPressed(ActionEvent event) {
        if (cart.getItemsOrdered().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Empty Cart", "Your cart is empty!");
        } else {
            showAlert(Alert.AlertType.INFORMATION,
                    "Order Placed",
                    String.format("Order placed successfully!%nTotal: %.2f $", cart.totalCost()));
        }
    }

    private void showFilteredMedia(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            tblMedia.setItems(cart.getItemsOrdered());
            return;
        }
        FilteredList<Media> filtered = new FilteredList<>(cart.getItemsOrdered());
        boolean byTitle = (radioBtnFilterTitle != null && radioBtnFilterTitle.isSelected());

        filtered.setPredicate(media -> {
            if (byTitle) {
                return media.getTitle() != null
                        && media.getTitle().toLowerCase().contains(keyword.toLowerCase());
            } else {
                return String.valueOf(media.getId()).contains(keyword);
            }
        });
        tblMedia.setItems(filtered);
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
