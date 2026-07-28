package repository;

import interfaces.ProductOperations;
import model.Product;

import java.util.ArrayList;
import java.util.List;

import connection.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO implements ProductOperations {

    private final Connection con;

    public ProductDAO(){
        con = DBConnection.getConnection();
        createTable();
    }
    private void createTable(){
        String sql = """
        create table if not exists products(
                id int generated always as identity primary key,
                name varchar(100),
                price double precision,
                quantity int,
                description text,
                category varchar(100),
                rating double precision
        );
        """;
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void addProduct(Product p) {
        String sql = """
                insert into products
                (name,price,quantity,description,category,rating)
                values(?,?,?,?,?,?);
                """;

        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,p.getName());
            ps.setDouble(2,p.getPrice());
            ps.setInt(3,p.getQuantity());
            ps.setString(4,p.getDescription());
            ps.setString(5,p.getCategory());
            ps.setDouble(6,p.getRating());
            ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> p = new ArrayList<>();
        String sql = "select * from products;";
        try(PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Product prod = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getDouble("rating")
                );
                p.add(prod);
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return p;
    }

    @Override
    public Product searchProduct(int id) {
        String sql = "select * from products where id= ?;";
        try(PreparedStatement ps = con.prepareStatement(sql);){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Product(rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getDouble("rating"));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateProduct(Product p) {
        String sql = """
                    update products
                    set
                        name = ?,
                        price = ?,
                        quantity = ?,
                        description = ?,
                        category = ?,
                        rating = ?
                        where id = ?;
                    """;
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,p.getName());
            ps.setDouble(2,p.getPrice());
            ps.setInt(3,p.getQuantity());
            ps.setString(4,p.getDescription());
            ps.setString(5,p.getCategory());
            ps.setDouble(6,p.getRating());
            ps.setInt(7,p.getId());
            ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void removeProduct(int id) {
        String sql = "delete from products where id =?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
