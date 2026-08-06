package dao;


import java.sql.*;
import java.util.ArrayList;
import model.Product;
import utility.DBConnection;



/**
 * DAO Layer
 *
 * This class is responsible for all database operations
 * related to Product.
 *
 * It performs:
 * Add
 * View
 * Update
 * Delete
 * Search
 */


public class ProductDAO {



    /**
     * Add new product into database
     */

    public boolean addProduct(Product product)
            throws SQLException {



        String query =
        "INSERT INTO products(name,category,price,quantity) VALUES(?,?,?,?)";



        try(Connection con =
                DBConnection.getConnection();


            PreparedStatement ps =
                con.prepareStatement(query)){



            ps.setString(1, product.getName());

            ps.setString(2, product.getCategory());

            ps.setDouble(3, product.getPrice());

            ps.setInt(4, product.getQuantity());



            return ps.executeUpdate() > 0;


        }

    }






    /**
     * Retrieve all products
     */

    public ArrayList<Product> getAllProducts()
            throws SQLException {



        ArrayList<Product> products =
                new ArrayList<>();



        String query =
                "SELECT * FROM products";



        try(Connection con =DBConnection.getConnection();


            Statement st =con.createStatement();


            ResultSet rs = st.executeQuery(query)){

            while(rs.next()){

                Product product =
                        new Product(


                        rs.getInt("id"),

                        rs.getString("name"),

                        rs.getString("category"),

                        rs.getDouble("price"),

                        rs.getInt("quantity")

                        );



                products.add(product);


            }


        }


        return products;


    }






    /**
     * Update existing product
     */

    public boolean updateProduct(Product product)
            throws SQLException {



        String query =
        "UPDATE products SET name=?, category=?, price=?, quantity=? WHERE id=?";



        try(Connection con =
                DBConnection.getConnection();


            PreparedStatement ps =
                con.prepareStatement(query)){



            ps.setString(1, product.getName());

            ps.setString(2, product.getCategory());

            ps.setDouble(3, product.getPrice());

            ps.setInt(4, product.getQuantity());

            ps.setInt(5, product.getId());



            return ps.executeUpdate() > 0;


        }

    }








    /**
     * Delete product using ID
     */

    public boolean deleteProduct(int id)
            throws SQLException {



        String query =
                "DELETE FROM products WHERE id=?";



        try(Connection con =
                DBConnection.getConnection();


            PreparedStatement ps =
                con.prepareStatement(query)){



            ps.setInt(1,id);



            return ps.executeUpdate() > 0;


        }


    }







    /**
     * Search product by name
     */

    public ArrayList<Product> searchProduct(String name)
            throws SQLException {



        ArrayList<Product> products =
                new ArrayList<>();



        String query =
        "SELECT * FROM products WHERE name LIKE ?";



        try(Connection con =
                DBConnection.getConnection();


            PreparedStatement ps =
                con.prepareStatement(query)){



            ps.setString(1,"%"+name+"%");



            ResultSet rs =
                    ps.executeQuery();



            while(rs.next()){



                Product product =
                        new Product(


                        rs.getInt("id"),

                        rs.getString("name"),

                        rs.getString("category"),

                        rs.getDouble("price"),

                        rs.getInt("quantity")

                        );



                products.add(product);


            }


        }



        return products;


    }



}