import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface StockOperations{
    void addProduct(Product product);
    void viewProducts();
    void updateStock(int productId, int quantity);
    void searchProduct(int productId);
}

// Product class
class Product{
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Product (int id,String name, int quantity, double price){
        this.id=id;
        this.name=name;
        this.quantity=quantity;
        this.price=price;
    } 
    
    public int getId(){
        return id;
    }

    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    public int getQuantity(){
        return quantity;
    }

    public void display(){
        System.out.println("Product ID:"+id);
        System.out.println("Product Name:"+name);
        System.out.println("Quantity:"+quantity);
        System.out.println("Price:"+price);
    }
}

// Inventory Class
class Inventory implements StockOperations{
    private ArrayList<Product>products=new ArrayList<>();

    // @Override
    public void addProduct(Product product){
        products.add(product);
        System.out.println("Product Added Successfully!");
    }

    // @Override
    public void viewProducts(){
        if(products.isEmpty()){
            System.out.println("No Products Available");
            return;
        }

        for(Product p:products){
            p.display();
        }
    }

    // @Override
    public void updateStock(int productId, int quantity){
        for(Product p:products){
            if(p.getId() == productId){
                p.setQuantity(quantity);
                System.out.println("Stock Updated Successfully!");
                return;
            }
        }
        System.out.println("Product Not Found!");
    }

    // @Override
    public void searchProduct(int productId){
        for(Product p:products){
            if(p.getId()==productId){
                p.display();
                return;
            }
        }
        System.out.println("Product Not Found!");
    }
}

// Main class
public class InventaryManagementSystem{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        StockOperations inventory=new Inventory();

        int choice;
        do{
            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1.Add Product");
            System.out.println("2.View Products");
            System.out.println("3.Update Stock");
            System.out.println("4.Search Product");
            System.out.println("5.Exit");

            System.out.print("Enter your choice:");
            choice=s.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter Product Id:");
                    int id=s.nextInt();

                    s.nextLine();

                    System.out.print("Enter Product Name:");
                    String name=s.nextLine();

                    System.out.print("Enter Qunatity:");
                    int qty=s.nextInt();

                    System.out.print("Enter Price:");
                    double price=s.nextDouble();

                    Product product=new Product(id,name,qty,price);

                    inventory.addProduct(product);
                    break;

                case 2:
                    inventory.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID:");
                    int updateId=s.nextInt();

                    System.out.print("Enter new Quantity:");
                    int newQty=s.nextInt();

                    inventory.updateStock(updateId,newQty);
                    break;

                case 4:
                    System.out.print("Enter Product Id:");
                    int searchId=s.nextInt();

                    inventory.searchProduct(searchId);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice:");
            }
        }
        while(choice != 5);
        s.close();
    }
}