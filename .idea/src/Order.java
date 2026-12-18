public class Order {
    private String customer;
    private String itemName;

    public Order() {
    }

    public Order(String customer, String itemName) {
        this.customer = customer;
        this.itemName = itemName;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void printInfo() {
        System.out.println("Order: " + customer + " -> " + itemName);
    }
}
