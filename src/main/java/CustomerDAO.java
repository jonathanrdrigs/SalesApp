/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    private DBConnection db;

    public CustomerDAO(String url, String user, String pass) {
        db = new DBConnection(url, user, pass);
    }

    public List<Customer> listAll() throws SQLException {
        List<Customer> list = new ArrayList<>();
        db.connect();
        Statement st = db.getConnection().createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customer");
        while (rs.next()) {
            Customer c = new Customer();
            c.setCustomerId(rs.getInt("CUSTOMER_ID"));
            c.setCustName(rs.getString("CUST_NAME"));
            c.setCity(rs.getString("CITY"));
            c.setGrade(rs.getInt("GRADE"));
            c.setSalesmanId(rs.getInt("SALESMAN_ID"));
            list.add(c);
        }
        rs.close(); st.close(); db.disconnect();
        return list;
    }

    public Customer getById(int id) throws SQLException {
        Customer c = null;
        db.connect();
        PreparedStatement ps = db.getConnection()
            .prepareStatement("SELECT * FROM customer WHERE CUSTOMER_ID=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            c = new Customer();
            c.setCustomerId(rs.getInt("CUSTOMER_ID"));
            c.setCustName(rs.getString("CUST_NAME"));
            c.setCity(rs.getString("CITY"));
            c.setGrade(rs.getInt("GRADE"));
            c.setSalesmanId(rs.getInt("SALESMAN_ID"));
        }
        rs.close(); ps.close(); db.disconnect();
        return c;
    }

    public boolean insert(Customer c) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "INSERT INTO customer (CUST_NAME, CITY, GRADE, SALESMAN_ID) VALUES (?,?,?,?)");
        ps.setString(1, c.getCustName());
        ps.setString(2, c.getCity());
        ps.setInt(3, c.getGrade());
        ps.setInt(4, c.getSalesmanId());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean update(Customer c) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "UPDATE customer SET CUST_NAME=?, CITY=?, GRADE=?, SALESMAN_ID=? WHERE CUSTOMER_ID=?");
        ps.setString(1, c.getCustName());
        ps.setString(2, c.getCity());
        ps.setInt(3, c.getGrade());
        ps.setInt(4, c.getSalesmanId());
        ps.setInt(5, c.getCustomerId());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean delete(int id) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "DELETE FROM customer WHERE CUSTOMER_ID=?");
        ps.setInt(1, id);
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }
}