package basedatos;

import java.sql.Date;

public class OrderController {

    private OrderDAO dao = new OrderDAO();

    public void addOrder(int id, int customerId, Date date) {
        dao.insert(new Order(id, customerId, date));
    }
}