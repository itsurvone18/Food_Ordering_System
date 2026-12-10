class Dessert extends Product {
    Dessert(int id, String name, double price, int stock) {
    super(id, name, price, stock);
    }

    @Override
    
    void show() {
        System.out.println(getId() + ". [Dessert] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}
