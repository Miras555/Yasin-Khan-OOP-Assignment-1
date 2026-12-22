// Ясин Хан
public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Tea pot");
        products[0].setCategory("Kitchen");
        products[0].setPrice(7900);

        products[1] = new Product("Compass", "Navigation", 3450);

        products[2] = new Product();
        products[2].setName("Watercolor set");
        products[2].setCategory("Art");
        products[2].setPrice(5200);

        products[3] = new Product("Hammock", "Camping", 12500);
        products[4] = new Product("Bicycle bell", "Cycling", 1850);

        for (Product product : products) {
            System.out.println(product);
        }
    }
}
