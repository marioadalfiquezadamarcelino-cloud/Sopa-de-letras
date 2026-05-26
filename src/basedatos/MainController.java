package basedatos;


import java.sql.Date;

public class MainController {

    CustomerDAO cDAO = new CustomerDAO();
    OrderDAO oDAO = new OrderDAO();
    ShipmentDAO sDAO = new ShipmentDAO();

    public void addCustomer(int id, String name) {
        cDAO.insert(new Customer(id, name));
    }

    public void addOrder(int id, int customerId, Date date) {
        oDAO.insert(new Order(id, customerId, date));
    }

    public void addShipment(int id, int orderId, Date date) {
        sDAO.insert(new Shipment(id, orderId, date));
    }
}