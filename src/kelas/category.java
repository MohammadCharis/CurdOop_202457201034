package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class category extends koneksi{
    
   private int categoryId;
   private String categoryName;
   

    private final Connection Koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;

    public category() {
        Koneksi = super.configDB();
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
    public ResultSet loadData() {

        try {
            query = "SELECT * FROM category";

            st = Koneksi.createStatement();
            rs = st.executeQuery(query);

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public void tambah() {

        try {
            query = "INSERT INTO category VALUES (?, ?)";

            ps = Koneksi.prepareStatement(query);
            ps.setInt(1, this.categoryId);
            ps.setString(2, this.categoryName);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void ubah() {

        try {
            query = "UPDATE category SET categoryName = ? WHERE categoryId = ?";

            ps = Koneksi.prepareStatement(query);
            ps.setString(1, this.categoryName);
            ps.setInt(2, this.categoryId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void hapus() {

        try {
            query = "DELETE FROM category WHERE categoryId = ?";

            ps = Koneksi.prepareStatement(query);
            ps.setInt(1, this.categoryId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public ResultSet dataCB() {
        try {
            query = "SELECT categoryName FROM category";

            st = Koneksi.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public ResultSet konversi() {
        try {
            query = "SELECT categoryId FROM category WHERE categoryName = ?";

            ps = Koneksi.prepareStatement(query);
            ps.setString(1, this.categoryName);

            rs = ps.executeQuery();
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public ResultSet autoID() {
        try {
            query = "SELECT COALESCE(MAX(categoryId), 0) AS ID FROM category";
            st = Koneksi.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }
    
}
