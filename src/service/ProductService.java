package service;


import dao.ProductDAO;
import java.util.ArrayList;
import model.Product;
import utility.Validation;



/**
 * Service Layer
 *
 * Handles business logic and validation.
 * Communicates between Main and DAO layer.
 */


public class ProductService {


    private final ProductDAO dao;

    // Constructor

    public ProductService(){
        dao = new ProductDAO();
    }

    // Add Product

    public void addProduct(Product product){
        try{
            if(!Validation.isValidProduct(
                    product.getName(),
                    product.getPrice(),
                    product.getQuantity()
            )){
                System.out.println( "Invalid Product Information");
                return;
            }

            boolean result =dao.addProduct(product);

            if(result){
                System.out.println( "Product Added Successfully");
            }
            else{
                System.out.println("Product Not Added");
            }



        }
        catch(Exception e){

            System.out.println(
                    "Add Product Error: "
                    + e.getMessage()
            );

        }


    }






    // View All Products

    public void viewProducts(){



        try{


            ArrayList<Product> products =
                    dao.getAllProducts();



            if(products.isEmpty()){


                System.out.println(
                        "No Products Available"
                );

                return;

            }
            for(Product product : products){
                System.out.println(product);
            }
        }
        catch(Exception e){
            System.out.println(
                    "Unable to load products: "
                    + e.getMessage()
            );


        }



    }







    // Update Product


    public void updateProduct(Product product){


        try{


            if(!Validation.isValidProduct(

                    product.getName(),

                    product.getPrice(),

                    product.getQuantity()

            )){


                System.out.println(
                        "Invalid Product Data"
                );


                return;

            }



            boolean result =
                    dao.updateProduct(product);



            if(result){


                System.out.println(
                        "Product Updated Successfully"
                );


            }
            else{


                System.out.println(
                        "Product Not Found"
                );


            }



        }
        catch(Exception e){
            System.out.println(
                    "Update Error: "
                    + e.getMessage()
            );
        }
    }
        // Delete Product


    public void deleteProduct(int id){
        try{
            boolean result =
                    dao.deleteProduct(id);



            if(result){
                System.out.println(
                        "Product Deleted Successfully"
                );

            }
            else{
                System.out.println(
                        "Product Not Found"
                );
            }

        }
        catch(Exception e){
            System.out.println(
                    "Delete Error: "
                    + e.getMessage()
            );


        }


    }







    // Search Product


    public void searchProduct(String name){


        try{


            ArrayList<Product> products =
                    dao.searchProduct(name);



            if(products.isEmpty()){


                System.out.println(
                        "No Product Found"
                );


                return;

            }




            for(Product product : products){


                System.out.println(product);
            }

        }
        catch(Exception e){


            System.out.println(
                    "Search Error: "
                    + e.getMessage()
            );


        }



    }


}