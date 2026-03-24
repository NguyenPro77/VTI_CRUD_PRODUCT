package shop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class ProductManagerUI extends JFrame {

    private JTextField txtName, txtPrice, txtQuantity;
    private JTextArea area;
    private ProductDAO dao = new ProductDAO();

    public ProductManagerUI() {
        setTitle("Product Manager");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        txtName = new JTextField(10);
        txtPrice = new JTextField(5);
        txtQuantity = new JTextField(5);
        area = new JTextArea(10, 30);

        add(new JLabel("Name"));
        add(txtName);
        add(new JLabel("Price"));
        add(txtPrice);
        add(new JLabel("Qty"));
        add(txtQuantity);

        JButton btnAdd = new JButton("Add");
        JButton btnView = new JButton("View");

        add(btnAdd);
        add(btnView);
        add(new JScrollPane(area));

        btnAdd.addActionListener(this::addProduct);
        btnView.addActionListener(this::viewProducts);
    }

    private void addProduct(ActionEvent e) {
        Product p = new Product(
                txtName.getText(),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtQuantity.getText())
        );
        dao.insert(p);
        JOptionPane.showMessageDialog(this, "Added!");
    }

    private void viewProducts(ActionEvent e) {
        List<Product> list = dao.getAll();
        area.setText("");

        for (Product p : list) {
            area.append(p.getId() + " - " + p.getName() + " - " + p.getPrice() + " - " + p.getQuantity() + "\n");
        }
    }

    public static void main(String[] args) {
        new ProductManagerUI().setVisible(true);
    }
}