/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
    private DBConnection db;

    public OrderDAO(String url, String user, String pass) {
        db = new DBConnection(url, user, pass);
    }

    public List<Order> listAll() throws SQLException {
        List<Order> list = new ArrayList<>();
        db.connect();
        Statement st = db.getConnection().createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM orders");
        while (rs.next()) {
            Order o = new Order();
            o.setOrdNo(rs.getInt("ORD_NO"));
            o.setPurchAmt(rs.getDouble("PURCH_AMT"));
            o.setOrdDate(rs.getString("ORD_DATE"));
            o.setCustomerId(rs.getInt("CUSTOMER_ID"));
            o.setSalesmanId(rs.getInt("SALESMAN_ID"));
            list.add(o);
        }
        rs.close(); st.close(); db.disconnect();
        return list;
    }

    public Order getById(int id) throws SQLException {
        Order o = null;
        db.connect();
        PreparedStatement ps = db.getConnection()
            .prepareStatement("SELECT * FROM orders WHERE ORD_NO=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            o = new Order();
            o.setOrdNo(rs.getInt("ORD_NO"));
            o.setPurchAmt(rs.getDouble("PURCH_AMT"));
            o.setOrdDate(rs.getString("ORD_DATE"));
            o.setCustomerId(rs.getInt("CUSTOMER_ID"));
            o.setSalesmanId(rs.getInt("SALESMAN_ID"));
        }
        rs.close(); ps.close(); db.disconnect();
        return o;
    }

    public boolean insert(Order o) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "INSERT INTO orders (PURCH_AMT, ORD_DATE, CUSTOMER_ID, SALESMAN_ID) VALUES (?,?,?,?)");
        ps.setDouble(1, o.getPurchAmt());
        ps.setString(2, o.getOrdDate());
        ps.setInt(3, o.getCustomerId());
        ps.setInt(4, o.getSalesmanId());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean update(Order o) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "UPDATE orders SET PURCH_AMT=?, ORD_DATE=?, CUSTOMER_ID=?, SALESMAN_ID=? WHERE ORD_NO=?");
        ps.setDouble(1, o.getPurchAmt());
        ps.setString(2, o.getOrdDate());
        ps.setInt(3, o.getCustomerId());
        ps.setInt(4, o.getSalesmanId());
        ps.setInt(5, o.getOrdNo());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean delete(int id) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "DELETE FROM orders WHERE ORD_NO=?");
        ps.setInt(1, id);
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }
}