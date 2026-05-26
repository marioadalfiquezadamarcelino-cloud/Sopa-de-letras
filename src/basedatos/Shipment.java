package basedatos;

import java.sql.Date;

public class Shipment {
    private int id;
    private int orderId;
    private Date date;

    public Shipment(int id, int orderId, Date date) {
        this.id = id;
        this.orderId = orderId;
        this.date = date;
    }

    public int getId() { return id; }
    public int getOrderId() { return orderId; }
    public Date getDate() { return date; }
}