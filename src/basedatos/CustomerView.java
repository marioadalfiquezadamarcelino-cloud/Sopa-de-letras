package basedatos;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CustomerView {

    private static DefaultTableModel model;
    private static JTable table;

    public static void main(String[] args) {

        CustomerController controller = new CustomerController();
        CustomerDAO dao = new CustomerDAO();

        JFrame frame = new JFrame("Customers");

        JTextField txtId = new JTextField(5);
        JTextField txtName = new JTextField(10);

        JButton btnAdd = new JButton("Agregar");
        JButton btnLoad = new JButton("Mostrar");

        // Tabla
        model = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0);
        table = new JTable(model);

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID:"));
        panel.add(txtId);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtName);
        panel.add(btnAdd);
        panel.add(btnLoad);

        frame.add(panel, "North");
        frame.add(new JScrollPane(table), "Center");

        // Evento agregar
        btnAdd.addActionListener(e -> {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            controller.addCustomer(id, name);
        });

        // Evento mostrar
        btnLoad.addActionListener(e -> {
            model.setRowCount(0); // limpiar tabla
            List<Customer> list = dao.getAll();

            for (Customer c : list) {
                model.addRow(new Object[]{
                        c.getId(),
                        c.getName()
                });
            }
        });

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}