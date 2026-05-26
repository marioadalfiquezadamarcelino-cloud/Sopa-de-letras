package basedatos;



public class CustomerController {

    private CustomerDAO dao;

    public CustomerController() {
        dao = new CustomerDAO();
    }

    // CREATE
    public void addCustomer(int id, String name) {
        Customer c = new Customer(id, name);
        dao.insert(c);
    }

    // DELETE
    public void deleteCustomer(int id) {
        dao.delete(id);
    }

    // UPDATE
    public void updateCustomer(int id, String name) {
        Customer c = new Customer(id, name);
        dao.update(c);
    }
}