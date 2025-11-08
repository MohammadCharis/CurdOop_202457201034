package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class user extends koneksi{
    
    private String userName, userEmail, userPassword, userFullName;
    private int userStatus;
    private final Connection Koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;

    public user() {
        Koneksi = super.configDB();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public int getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(int userStatus) {
        this.userStatus = userStatus;
    }

    public void TambahUser() {

        try {
            query = "INSERT INTO user VALUES (?, ?, MD5(?), ?, ?)";

            ps = Koneksi.prepareStatement(query);
            ps.setString(1, this.userName);
            ps.setString(2, this.userEmail);
            ps.setString(3, this.userPassword);
            ps.setString(4, this.userFullName);
            ps.setInt(5, this.userStatus);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void UbahUser() {

        if (this.userPassword.equals("")) {

            try {

                query = "UPDATE user SET userEmail = ?, userFullName = ?, userStatus = ? WHERE userName = ?";

                ps = Koneksi.prepareStatement(query);
                ps.setString(1, this.userEmail);
                ps.setString(2, this.userFullName);
                ps.setInt(3, this.userStatus);
                ps.setString(4, this.userName);
                ps.executeUpdate();
                ps.close();

                JOptionPane.showMessageDialog(null, "Data berhasil diubah");

            } catch (SQLException sQLException) {
                JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
            }

        } else {

            try {

                query = "UPDATE user SET userEmail = ?, userPassword = MD5(?), userFullName = ?, userStatus = ? WHERE userName = ?";

                ps = Koneksi.prepareStatement(query);
                ps.setString(1, this.userEmail);
                ps.setString(2, this.userPassword);
                ps.setString(3, this.userFullName);
                ps.setInt(4, this.userStatus);
                ps.setString(5, this.userName);
                ps.executeUpdate();
                ps.close();

                JOptionPane.showMessageDialog(null, "Data berhasil diubah");

            } catch (SQLException sQLException) {
                JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
            }
        }

    }

    public void HapusUser() {

        try {
            query = "DELETE FROM user WHERE userName = ?";

            ps = Koneksi.prepareStatement(query);
            ps.setString(1, this.userName);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }
    
    public ResultSet TampilUser() {

        try {
            query = "SELECT * FROM user";

            st = Koneksi.createStatement();
            rs = st.executeQuery(query);

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public void login() {
        query = "SELECT * FROM user WHERE userName = ? AND userPassword = MD5(?)";

        try {
            ps = Koneksi.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userPassword);

            rs = ps.executeQuery();
            if (rs.next()) {
                sesion.setUsername(rs.getString("userName"));
                sesion.setEmail(rs.getString("userEmail"));
                sesion.setFullName(rs.getString("userFullName"));
                sesion.setStatus("aktif");
            } else {
                sesion.setStatus("non aktif");
                JOptionPane.showMessageDialog(null, "Login gagal");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Login gagal");
        }
    }

    public void logOut() {
        sesion.setUsername("");
        sesion.setEmail("");
        sesion.setFullName("");
        sesion.setStatus("");
    }

   
}
