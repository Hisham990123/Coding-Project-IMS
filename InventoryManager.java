public class InventoryManager {
    private Product[] inventory;
    private int count;

    public InventoryManager() {
        this.inventory = new Product[1000];
        this.count = 0;
    }

    public void addProduct(Product newItem) {
        if (count < 1000) {
            inventory[count] = newItem;
            count++;
            System.out.println("Item has been added.");
        } else {
            System.out.println("Error: Inventory is full.");
        }
    }

    public void viewProducts() {
        if (count == 0) {
            System.out.println("There are currently no products.");
        } else {
            System.out.println("All Products:");
            for (int i = 0; i < inventory.length; i++) {
                if (inventory[i] != null) {
                    inventory[i].displayProductInfo();
                }
            }
        }
    }
    public Product searchProduct(int productId) throws ProductNotFoundException {
        for (int i=0; i < inventory.length; i++) {
            if (inventory[i] != null) {
                if (inventory[i].getProductId() == productId) {
                    return inventory[i];
                }
            }
        }
        throw new ProductNotFoundException("Product with ID: " + productId + " not found.");
    }

    public void updateProduct(int productId, double newPrice, int newQuantity) throws ProductNotFoundException{
        boolean found = false;

        for (int i = 0; i < inventory.length; i++) {
            if(inventory[i] != null) {
                if (inventory[i].getProductId() == productId) {
                    inventory[i].setPrice(newPrice);
                    inventory[i].setQuantity(newQuantity);
                    System.out.println("Successfully Updated.");
                    found = true;
                    break;
                }
            }
        }

        if (found == false) {
            throw new ProductNotFoundException("Product with ID: " + productId + "does not exist.");
        }
    }

    public void deleteProduct(int productId) throws ProductNotFoundException {
        boolean found = false;

        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].getProductId() == productId) {
                inventory[i] = null;
                System.out.println("Deleted.");
                found = true;
                break;
            }
        }

        if (!found) {
            throw new ProductNotFoundException("Product with ID: " + productId + "does not exist.");
        }
    }
}