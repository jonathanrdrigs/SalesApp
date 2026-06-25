/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesmanDAO {
    private DBConnection db;

    public SalesmanDAO(String url, String user, String pass) {
        db = new DBConnection(url, user, pass);
    }

    public List<Salesman> listAll() throws SQLException {
        List<Salesman> list = new ArrayList<>();
        db.connect();
        Statement st = db.getConnection().createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM salesman");
        while (rs.next()) {
            Salesman s = new Salesman();
            s.setSalesmanId(rs.getInt("SALESMAN_ID"));
            s.setName(rs.getString("NAME"));
            s.setCity(rs.getString("CITY"));
            s.setCommission(rs.getDouble("COMMISSION"));
            list.add(s);
        }
        rs.close(); st.close(); db.disconnect();
        return list;
    }

    public Salesman getById(int id) throws SQLException {
        Salesman s = null;
        db.connect();
        PreparedStatement ps = db.getConnection()
            .prepareStatement("SELECT * FROM salesman WHERE SALESMAN_ID=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            s = new Salesman();
            s.setSalesmanId(rs.getInt("SALESMAN_ID"));
            s.setName(rs.getString("NAME"));
            s.setCity(rs.getString("CITY"));
            s.setCommission(rs.getDouble("COMMISSION"));
        }
        rs.close(); ps.close(); db.disconnect();
        return s;
    }

    public boolean insert(Salesman s) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "INSERT INTO salesman (NAME, CITY, COMMISSION) VALUES (?,?,?)");
        ps.setString(1, s.getName());
        ps.setString(2, s.getCity());
        ps.setDouble(3, s.getCommission());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean update(Salesman s) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "UPDATE salesman SET NAME=?, CITY=?, COMMISSION=? WHERE SALESMAN_ID=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getCity());
        ps.setDouble(3, s.getCommission());
        ps.setInt(4, s.getSalesmanId());
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }

    public boolean delete(int id) throws SQLException {
        db.connect();
        PreparedStatement ps = db.getConnection().prepareStatement(
            "DELETE FROM salesman WHERE SALESMAN_ID=?");
        ps.setInt(1, id);
        boolean result = ps.executeUpdate() > 0;
        ps.close(); db.disconnect();
        return result;
    }
}