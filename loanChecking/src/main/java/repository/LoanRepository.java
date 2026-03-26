package repository;

import util.DBConnection;
import entity.LoanApplication;
import java.sql.*;

public class LoanRepository {

    public void addLoan(LoanApplication l) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO loan_application(customer_id, loan_amount, status) VALUES(?,?,?)");

            ps.setInt(1, l.getCustomerId());
            ps.setDouble(2, l.getLoanAmount());
            ps.setString(3, l.getStatus());

            ps.executeUpdate();
            System.out.println("Loan Application Saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewLoans() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM loan_application");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getInt("customer_id") + " " +
                        rs.getDouble("loan_amount") + " " +
                        rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}