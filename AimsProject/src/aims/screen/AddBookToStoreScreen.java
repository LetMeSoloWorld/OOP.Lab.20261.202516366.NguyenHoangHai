package aims.screen;

import javax.swing.*;
import aims.cart.Cart;
import aims.media.Book;
import aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfID = new JTextField(20);

    public AddBookToStoreScreen(Store s, Cart c) {
        super(s, c, "Add Book");
    }

    @Override
    protected void addExtraFields(JPanel f) {
        f.add(new JLabel("ID:"));
        f.add(tfID);
    }

    @Override
    protected void addItem() {
        store.addMedia(new Book(
            Integer.parseInt(tfID.getText()),
            tfTitle.getText(),
            tfCategory.getText(),
            Float.parseFloat(tfCost.getText())
        ));
    }
}   