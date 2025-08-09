package bank;

/**Customer model used for aggregation with Account.
 * @Author: Team Red 
 * @version: 2.0
 *  */
public class Customer {
    private final String id;
    private String name;

    public Customer(String id, String name) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Customer id required");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Customer name required");
        this.id = id.trim();
        this.name = name.trim();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "'}";
    }
}
