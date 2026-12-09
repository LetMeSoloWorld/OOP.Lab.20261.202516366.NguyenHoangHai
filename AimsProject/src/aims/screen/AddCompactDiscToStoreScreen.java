package aims.screen;

import javax.swing.*;
import aims.cart.Cart;
import aims.media.CompactDisc;
import aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfID = new JTextField(20);
    private JTextField tfDirector = new JTextField(20);
    private JTextField tfArtist = new JTextField(20);

    public AddCompactDiscToStoreScreen(Store s, Cart c) {
        super(s, c, "Add Compact Disc");
    }

    @Override
    protected void addExtraFields(JPanel f) {
        f.add(new JLabel("ID:"));       f.add(tfID);
        f.add(new JLabel("Director:")); f.add(tfDirector);
        f.add(new JLabel("Artist:"));   f.add(tfArtist);
    }

    @Override
    protected void addItem() {
        store.addMedia(new CompactDisc(
            Integer.parseInt(tfID.getText()),
            tfTitle.getText(),
            tfCategory.getText(),
            Float.parseFloat(tfCost.getText()),
            tfDirector.getText(),
            tfArtist.getText()
        ));
    }
}