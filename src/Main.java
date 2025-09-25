//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();

        manager.addProduct(new Product(1, "Apple", 250.00));
        manager.addProduct(new Product(2, "Banana", 600.00));
        manager.addProduct(new Product(3, "Orange", 300.00));

        System.out.println("Danh sách ban đầu:");
        manager.displayProducts();

        System.out.println("\nSửa sản phẩm id = 2: ");
        manager.updateProduct(2,"Kiwi", 200.00);
        manager.displayProducts();

        System.out.println("\nTìm kiếm sản phẩm tên 'Apple':");
        manager.searchByName("Apple");

        System.out.println("\nXoá sản phẩm id=3:");
        manager.deleteProduct(3);
        manager.displayProducts();

        System.out.println("\nSắp xếp tăng dần theo giá:");
        manager.sortByPriceAsc();
        manager.displayProducts();

        System.out.println("\nSắp xếp giảm dần theo giá:");
        manager.sortByPriceDesc();
        manager.displayProducts();
    }
}