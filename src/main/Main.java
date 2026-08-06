package main;

import java.util.Scanner;
import model.Product;
import service.ProductService;


public class Main {

    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        ProductService service = new ProductService();



        while (true) {
            System.out.println(" Product Management System ");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Exit");


            System.out.print("Enter choice: ");

            int choice = input.nextInt();



            switch(choice) {
                // ADD PRODUCT
                case 1:
                    input.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = input.nextLine();



                    System.out.print("Enter Category: ");
                    String category = input.nextLine();



                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();



                    System.out.print("Enter Quantity: ");
                    int quantity = input.nextInt();



                    Product product =
                            new Product(name,category,price,quantity);

                    service.addProduct(product);
                    break;


                // VIEW PRODUCTS
                case 2:
                    service.viewProducts();
                    break;

                // UPDATE PRODUCT
                case 3:
                    System.out.print("Enter Product ID: ");
                    int updateId = input.nextInt();


                    input.nextLine();


                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();



                    System.out.print("Enter New Category: ");
                    String newCategory = input.nextLine();



                    System.out.print("Enter New Price: ");
                    double newPrice = input.nextDouble();



                    System.out.print("Enter New Quantity: ");
                    int newQuantity = input.nextInt();



                    Product updatedProduct =
                            new Product(updateId,newName,newCategory,newPrice,newQuantity);

                    service.updateProduct(updatedProduct);
                    break;

                // DELETE PRODUCT
                case 4:
                    System.out.print("Enter Product ID to Delete: " );
                    int deleteId = input.nextInt();
                    service.deleteProduct(deleteId);
                    break;

                // SEARCH PRODUCT
                case 5:
                    input.nextLine();
                    System.out.print("Enter Product Name to Search: ");

                    String searchName =
                            input.nextLine();

                    service.searchProduct(searchName);
                    break;

                // EXIT
                case 6:
                    System.out.println(     "Application Closed");
                    input.close();

                    return;



                default:
                    System.out.println(    "Invalid Choice! Try Again."
                    );
            }
        }
    }
}