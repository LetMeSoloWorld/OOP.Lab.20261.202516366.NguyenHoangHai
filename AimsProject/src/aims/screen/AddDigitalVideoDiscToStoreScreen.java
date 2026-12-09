// AddDigitalVideoDiscToStoreScreen.java
package aims.screen;
import javax.swing.*;
import aims.cart.Cart;
import aims.media.DigitalVideoDisc;
import aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector = new JTextField(20), tfLength = new JTextField(20);
    public AddDigitalVideoDiscToStoreScreen(Store s, Cart c) { super(s, c, "Add DVD"); }
    @Override protected void addExtraFields(JPanel f) {
        f.add(new JLabel("Director:")); f.add(tfDirector);
        f.add(new JLabel("Length:")); f.add(tfLength);
    }
    @Override protected void addItem() {
        store.addMedia(new DigitalVideoDisc(tfTitle.getText(), tfCategory.getText(),
            tfDirector.getText(), Integer.parseInt(tfLength.getText()), Float.parseFloat(tfCost.getText())));
    }
}