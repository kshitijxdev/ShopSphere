package model;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String description;
    private String category;
    private double rating;

    public Product(String name, double price, int quantity, String description, String category, double rating){
        this.name=name;
        this.price=price;
        this.quantity=quantity;
        this.description=description;
        this.category=category;
        this.rating=rating;
    }
    public Product(int id, String name, double price, int quantity, String description, String category, double rating){
        this.id=id;
        this.name=name;
        this.price=price;
        this.quantity=quantity;
        this.description=description;
        this.category=category;
        this.rating=rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {this.price = price;}

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return """
            ------------------------------
            Product ID : %d
            Name       : %s
            Price      : %.2f
            Quantity   : %d
            Description: %s
            Category   : %s
            Rating     : %.1f
            ------------------------------
            """.formatted(
                id,
                name,
                price,
                quantity,
                description,
                category,
                rating
        );
    }
}
