package aims.screen;

import java.awt.*;

import javax.naming.LimitExceededException;
import javax.swing.*;
import aims.cart.Cart;
import aims.exception.PlayerException;
import aims.media.*;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media, Cart cart) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel(media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnAdd = new JButton("Add to cart");
        btnAdd.addActionListener(e -> {
            try {
                cart.addMedia(media);
                JOptionPane.showMessageDialog(this, "Added to cart: " + media.getTitle());
            } catch (LimitExceededException error) {
                JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        container.add(btnAdd);

        if (media instanceof Playable playable) {
            JButton btnPlay = new JButton("Play");
            btnPlay.addActionListener(e -> {
                try {
                    playable.play();
                    JDialog dialog = new JDialog();
                    dialog.setTitle("Playing Media");
                    dialog.add(new JLabel("Playing: " + media.getTitle(), SwingConstants.CENTER));
                    dialog.setSize(300, 150);
                    dialog.setLocationRelativeTo(this);
                    dialog.setVisible(true);
                } catch (PlayerException error) {
                    JOptionPane.showMessageDialog(this, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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