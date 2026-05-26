package basedatos;


import javax.swing.*;
import java.sql.Date;

public class MainView {

    public static void main(String[] args) {

        MainController controller = new MainController();
        CustomerDAO cDAO = new CustomerDAO();
        OrderDAO oDAO = new OrderDAO();

        JFrame frame = new JFrame("CRUD Tienda");
        JPanel panel = new JPanel();

        JTextField txtId = new JTextField(5);
        JTextField txtName = new JTextField(10);
        JTextField txtDate = new JTextField(10);

        JComboBox<Customer> comboCustomers = new JComboBox<>();
        JComboBox<Order> comboOrders = new JComboBox<>();

        for (Customer c : cDAO.getAll()) comboCustomers.addItem(c);
        for (Order o : oDAO.getAll()) comboOrders.addItem(o);

        JButton btnCustomer = new JButton("Add Customer");
        JButton btnOrder = new JButton("Add Order");
        JButton btnShipment = new JButton("Add Shipment");

        btnCustomer.addActionListener(e -> {
            controller.addCustomer(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText()
            );
        });

        btnOrder.addActionListener(e -> {
            Customer c = (Customer) comboCustomers.getSelectedItem();
            controller.addOrder(
                    Integer.parseInt(txtId.getText()),
                    c.getId(),
                    Date.valueOf(txtDate.getText())
            );
        });

        btnShipment.addActionListener(e -> {
            Order o = (Order) comboOrders.getSelectedItem();
            controller.addShipment(
                    Integer.parseInt(txtId.getText()),
                    o.getId(),
                    Date.valueOf(txtDate.getText())
            );
        });

        panel.add(new JLabel("ID"));
        panel.add(txtId);
        panel.add(new JLabel("Nombre"));
        panel.add(txtName);
        panel.add(new JLabel("Fecha"));
        panel.add(txtDate);

        panel.add(comboCustomers);
        panel.add(comboOrders);

        panel.add(btnCustomer);
        panel.add(btnOrder);
        panel.add(btnShipment);

        frame.add(panel);
        frame.setSize(500, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}