package model;

/**
 * Product Model Class
 *
 * This class represents a product entity.
 * It contains product information that will
 * be stored in the database.
 */

public class Product {


    // Product attributes

    private int id;

    private String name;

    private String category;

    private double price;

    private int quantity;



    /**
     * Constructor used when adding a new product.
     *
     * ID is generated automatically by database.
     */

    public Product(String name,String category,double price,int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Constructor used when retrieving
     * product data from database.
     */

    public Product(int id,String name, String category,double price, int quantity)
     {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
       this.quantity = quantity;
    }

    /**
     * Displays product information
     * in readable format.
     */

    @Override
    public String toString() {
        return 
        "Product ID: " + id +
        "\nName: " + name +
        "\nCategory: " + category +
        "\nPrice: " + price +
        "\nQuantity: " + quantity;
    }
}