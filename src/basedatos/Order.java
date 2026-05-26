package basedatos;

import java.sql.Date;

public class Order {
    private int id;
    private int customerId;
    private Date date;

    public Order(int id, int customerId, Date date) {
        this.id = id;
        this.customerId = customerId;
        this.date = date;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public Date getDate() { return date; }

    @Override
    public String toString() {
        return "Order " + id;
    }
}