/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.utils;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 *
 * Chay tren may ca nhan thi dung gia tri mac dinh ben duoi (MySQL localhost).
 * Khi dua len internet, dat 3 bien moi truong DB_URL, DB_USER, DB_PASS
 * tren trang quan tri cua nha cung cap (Render, VPS...) de tro toi
 * database that, khong can sua code. Xem huong dan trong DEPLOY.md.
 */
public class Constants {
    public static final String DB_URL = env("DB_URL",
            "jdbc:mysql://localhost:3306/ankhuya?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh");
    public static final String USER = env("DB_USER", "root");
    public static final String PASS = env("DB_PASS", "");

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
