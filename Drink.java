class Drink extends Product {
    Drink(int id, String name, double price, int stock) 
    
    {
    super(id, name, price, stock);
    }

    
    @Override
    
    void show()
    
    {
        System.out.println(getId() + ". [Drink] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}
