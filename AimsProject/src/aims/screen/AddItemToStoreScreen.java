package aims.screen;

import java.awt.*;
import javax.swing.*;
import aims.cart.Cart;
import aims.store.Store;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected Cart cart;
    protected JTextField tfTitle = new JTextField(20);
    protected JTextField tfCategory = new JTextField(20);
    protected JTextField tfCost = new JTextField(20);

    public AddItemToStoreScreen(Store store, Cart cart, String title) {
        this.store = store;
        this.cart = cart;
        setTitle(title);
        setSize(450, 350);
        setLayout(new BorderLayout());

        JMenuBar mb = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem miStore = new JMenuItem("View store");
        miStore.addActionListener(e -> { dispose(); new StoreScreen(store, cart); });
        menu.add(miStore);
        mb.add(menu);
        add(mb, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Title:")); form.add(tfTitle);
        form.add(new JLabel("Category:")); form.add(tfCategory);
        form.add(new JLabel("Cost:")); form.add(tfCost);
        addExtraFields(form);
        add(form, BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add to Store");
        btnAdd.addActionListener(e -> {
            addItem();
            JOptionPane.showMessageDialog(this, "Added successfully!");
            dispose();
            new StoreScreen(store, cart);
        });
        add(btnAdd, BorderLayout.SOUTH);
        setVisible(true);
    }

    protected abstract void addExtraFields(JPanel form);
    protected abstract void addItem();
}