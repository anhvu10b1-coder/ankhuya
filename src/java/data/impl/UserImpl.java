/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import data.dao.UserDao;
import data.driver.MySQLDriver;
import model.User;
import java.sql.*;
/**
 *
 * @author HUYNH BAO QUOC DUNG
 *
 * Moi ham tu mo ket noi va dong lai bang try-with-resources.
 * Truoc day ket noi mo 1 lan o bien con va khong bao gio dong,
 * trang chat goi findAdmin() moi 3 giay nen MySQL nhanh het ket noi.
 */
public class UserImpl implements UserDao {
    public User findUser(String emailphone, String password){
        String sql;
        if(emailphone.contains("@"))
            sql = "select * from users where email=? and password=?";
        else
            sql = "select * from users where phone=? and password=?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return null;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setString(1, emailphone);
                sttm.setString(2, password);
                try (ResultSet rs = sttm.executeQuery()) {
                    if(rs.next()){
                        return mapUser(rs);
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(UserImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public boolean existsEmail(String email){
        return exists("select 1 from users where email=?", email);
    }

    public boolean existsPhone(String phone){
        return exists("select 1 from users where phone=?", phone);
    }

    private boolean exists(String sql, String value){
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return true; // on error, refuse to create the account
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setString(1, value);
                try (ResultSet rs = sttm.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException ex) {
            System.getLogger(UserImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return true; // on error, refuse to create the account
    }

    public boolean insert(String name, String email, String phone, String password, String role){
        String sql = "insert into users(name, email, phone, password, role) values(?,?,?,?,?)";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return false;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                sttm.setString(1, name);
                sttm.setString(2, email);
                sttm.setString(3, phone);
                sttm.setString(4, password);
                sttm.setString(5, role);
                return sttm.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            System.getLogger(UserImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    public User findById(int id){
        return findOne("select * from users where id=?", id);
    }

    public User findAdmin(){
        return findOne("select * from users where role='admin' order by id limit 1", null);
    }

    private User findOne(String sql, Integer id){
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return null;
            }
            try (PreparedStatement sttm = con.prepareStatement(sql)) {
                if (id != null) {
                    sttm.setInt(1, id);
                }
                try (ResultSet rs = sttm.executeQuery()) {
                    if (rs.next()) {
                        return mapUser(rs);
                    }
                }
            }
        } catch (SQLException ex) {
            System.getLogger(UserImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        return new User(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                rs.getString("phone"), rs.getString("password"), rs.getString("role"));
    }
}
