abstract class Product 

   {
    private int id;
    private String name;
    private double price;
    private int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    int getStock() {
        return stock;
    }

    void reduceStock(int quantity) {
        stock -= quantity;
    }

    abstract void show();
}
