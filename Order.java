class Order implements Orderable 

{
    private Product[] items;
    private int[] quantities;
    private int count;

    Order(int size) {
        items = new Product[size];
        quantities = new int[size];
        count = 0;
    }

    void add(Product product, int quantity) 
    
    {
        int position = -1;

        for (int i = 0; i < count; i++) {
            if (items[i].getId() == product.getId()) {
                position = i;
                break;
    }
            
        }

        if (position == -1) {
            position = count;
            items[count] = product;
            quantities[count] = 0;
            count++;
         }

        quantities[position] += quantity;
        product.reduceStock(quantity);
    }

    
    @Override
    
    public double getTotal() 
    
    {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += items[i].getPrice() * quantities[i];
        }

        return total;
    }

    void printReceipt() {
        System.out.println("\n=== RECEIPT ===");

        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + " x "
                    + quantities[i] + " = PHP "
                    + (items[i].getPrice() * quantities[i]));
        }

        System.out.println("Total: PHP " + getTotal());
    }
}
