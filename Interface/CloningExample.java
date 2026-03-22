public class CloningExample {

    public static void main(String[] args) throws Exception {

        Product p1 = new Product("Laptop", 50000);
        Product p2 = (Product) p1.clone();

        System.out.println(p1.name + " " + p1.price);
        System.out.println(p2.name + " " + p2.price);
    }
}

class Product implements Cloneable {

    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}