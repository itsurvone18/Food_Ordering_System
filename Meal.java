class Meal extends Product
    
{
    Meal(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    
}

    @Override

    
    void show() 
    
    {
        System.out.println(getId() + ". [Meal] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}
