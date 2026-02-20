package projetos.project_cinco.scr.entities;

public class Product {
    public String name;
    public double price;
    public int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Cácula valor total no estoque
    public double totalValueInStock() {
        return price * quantity;
    }

    // Adiciona produto no estoque
    public void addProducts(int quantity) {
        this.quantity += quantity;
    }

    // Remove produto do estoque
    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    // Método toString
    public String toString() {
        return name + ", R$ "
                + String.format("%.2f", price) + ", "
                + quantity + " Unidades, "
                + "Total: R$" + String.format("%.2f", totalValueInStock());
    }

}
