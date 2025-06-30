
package Backend;

public class Purchase {
    private int id;
    private long cnic;
    private String personName;
    private String address;
    private String productName;
    private int quantity;
    private double amount;
     public Purchase() {

    }

     public Purchase(int id, long cnic, String personName, String address, String productName, int quantity, double amount) {
        this.id = id;
        this.cnic = cnic;
        this.personName = personName;
        this.address = address;
        this.productName = productName;
        this.quantity = quantity;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public long getCnic() {
        return cnic;
    }

    public String getPersonName() {
        return personName;
    }

    public String getAddress() {
        return address;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }
      public double getAmount() {
        return amount;
    }

    // Setter methods
    public void setId(int id) {
        this.id = id;
    }

    public void setCnic(long cnic) {
        this.cnic = cnic;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
      public void setAmount(double amount) {
        this.amount=amount;
    }
}
