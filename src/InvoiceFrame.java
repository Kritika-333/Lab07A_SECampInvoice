import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class InvoiceFrame extends JFrame {
    private JTextField nameField, addressField, productField, priceField, qtyField;
    private JTextArea outputArea;
    private ArrayList<LineItem> items = new ArrayList<>();

    public InvoiceFrame() {
        setTitle("SE Camp Invoice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Invoice Input"));

        inputPanel.add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Customer Address:"));
        addressField = new JTextField();
        inputPanel.add(addressField);

        inputPanel.add(new JLabel("Product Name:"));
        productField = new JTextField();
        inputPanel.add(productField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Quantity:"));
        qtyField = new JTextField();
        inputPanel.add(qtyField);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Item");
        JButton showButton = new JButton("Show Invoice");
        buttonPanel.add(addButton);
        buttonPanel.add(showButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            try {
                Product p = new Product(productField.getText(), Double.parseDouble(priceField.getText()));
                int qty = Integer.parseInt(qtyField.getText());
                items.add(new LineItem(p, qty));
                JOptionPane.showMessageDialog(this, "Item added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });

        showButton.addActionListener(e -> {
            Invoice invoice = new Invoice(nameField.getText(), addressField.getText());
            for (LineItem item : items)
                invoice.addItem(item);
            outputArea.setText(invoice.toString());
        });
    }
}
