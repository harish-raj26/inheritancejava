
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Level 1: Start with the original product price.
    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warranty;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    // Level 2: Add 18% GST to the original price.
    @Override
    double finalPrice() {
        double amount = super.finalPrice();
        amount = amount + (amount * 18 / 100);
        return amount;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warranty, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Level 3: Subtract the flat exchange discount after GST.
    @Override
    double finalPrice() {
        double amount = super.finalPrice();
        amount = amount - exchangeDiscount;
        return amount;
    }
}

public class inheritance5 {
    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
            101, "Galaxy S25", 50000,
            12, "Samsung",
            8, 256, 5000,
            5000
        );

        System.out.println("Product: " + s1.name);
        System.out.println("Brand: " + s1.brand);
        System.out.println("RAM: " + s1.ram + " GB");
        System.out.println("Storage: " + s1.storage + " GB");

        System.out.println("Final Price: Rs. " + s1.finalPrice());
    }
}
