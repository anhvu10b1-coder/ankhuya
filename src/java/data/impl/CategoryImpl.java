/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import data.dao.CategoryDao;
import data.driver.MySQLDriver;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;
import model.Category;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 */
public class CategoryImpl implements CategoryDao {
    public List<Category> findAll(){
        List<Category> lstCategory = new ArrayList<>();
        String str = "select * from categories";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) {
                return lstCategory;
            }
            try (PreparedStatement sttm = con.prepareStatement(str);
                 ResultSet rs = sttm.executeQuery()) {
                while(rs.next()){
                    int id = rs.getInt("id");
                    String name =  rs.getString("name");
                    lstCategory.add(new Category(id, name));
                }
            }
        } catch (SQLException ex) {
            System.getLogger(CategoryImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return lstCategory;
    }
    public void insert(String name){
        
    }
    public void delete(int id){
        
    }
    public void update(int id, String newName){
        
    }
    public Category find(int id){
        return null;
    }
}
