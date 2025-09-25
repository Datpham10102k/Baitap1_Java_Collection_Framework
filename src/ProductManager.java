import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class ProductManager {
    private List<Product> products =  new LinkedList<>();

    public void addProduct(Product product){
        products.add(product);
    }
    public boolean updateProduct(int id, String newName, double newPrice){
        for ( Product p : products) {
            if (p.getId() == id) {
                p.setName(newName);
                p.setPrice(newPrice);
                return true;
            }
        }
        return false;
    }
    public boolean deleteProduct(int id){
        return products.removeIf(p -> p.getId() == id);
    }
    public void displayProducts(){
        if(products.isEmpty()){
            System.out.println("Danh sách trống!");
        }else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
    }
    public void searchByName(String name){
        boolean found = false;
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }
        if(!found){
            System.out.println("Không tìm thấy nào có tên chứa " + name);
        }
    }
    public void sortByPriceAsc(){
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }
    public void sortByPriceDesc(){
        products.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
    }
}
