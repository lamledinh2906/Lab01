package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

import javax.swing.*;
import javax.swing.border.BorderFactory;
import java.awt.*;

/**
 * GUI panel representing one Media item in the Store Screen.
 */
public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media, Cart cart) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton btnAddToCart = new JButton("Add to cart");
        btnAddToCart.addActionListener(e -> {
            try {
                cart.addMedia(media);
                JOptionPane.showMessageDialog(
                        MediaStore.this,
                        "\"" + media.getTitle() + "\" has been added to cart!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (LimitExceededException ex) {
                JOptionPane.showMessageDialog(
                        MediaStore.this,
                        ex.getMessage(),
                        "Cart Full", JOptionPane.ERROR_MESSAGE);
            }
        });
        container.add(btnAddToCart);

        if (media instanceof Playable) {
            JButton btnPlay = new JButton("Play");
            btnPlay.addActionListener(e -> {
                try {
                    ((Playable) media).play();
                    JOptionPane.showMessageDialog(
                            MediaStore.this,
                            "Now playing: \"" + media.getTitle() + "\"",
                            "Playing", JOptionPane.INFORMATION_MESSAGE);
                } catch (PlayerException ex) {
                    JOptionPane.showMessageDialog(
                            MediaStore.this,
                            ex.getMessage(),
                            "Player Error", JOptionPane.ERROR_MESSAGE);
                }
            });
            container.add(btnPlay);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}
