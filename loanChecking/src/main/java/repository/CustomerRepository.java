package repository;

import util.DBConnection;
import entity.Customer;
import java.sql.*;

public class CustomerRepository {

    public void addCustomer(Customer c) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO customer(name, age, salary, credit_score) VALUES(?,?,?,?)");

            ps.setString(1, c.getName());
            ps.setInt(2, c.getAge());
            ps.setDouble(3, c.getSalary());
            ps.setInt(4, c.getCreditScore());

            ps.executeUpdate();
            System.out.println("Customer Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCustomers() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM customer");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getInt("age") + " " +
                        rs.getDouble("salary") + " " +
                        rs.getInt("credit_score"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}