/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package data.dao;

import model.User;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 */
public interface UserDao {
    public User findUser(String emailphone, String password);
    public boolean existsEmail(String email);
    public boolean existsPhone(String phone);
    public boolean insert(String name, String email, String phone, String password, String role);
    /** Tim user theo id (de mo cuoc chat voi khach), khong thay thi null. */
    public User findById(int id);
    /** Tai khoan admin cua quan (nguoi nhan tin nhan cua khach). */
    public User findAdmin();
}
