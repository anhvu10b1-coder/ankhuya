package controller;

import data.dao.Database;
import data.dao.ProductDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import model.Category;

/**
 * Thêm một món ăn mới. Ảnh được tải lên /assets/images và
 * tên file được lưu vào cột products.image. Access is restricted to logged-in
 * users by filter.AuthFilter.
 */
@WebServlet(name = "AddProductServlet", urlPatterns = {"/addproduct"})
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 6 * 1024 * 1024)
public class AddProductServlet extends HttpServlet {

    private static final List<String> EXTENSIONS = List.of("png", "jpg", "jpeg", "gif", "webp");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = trim(request.getParameter("name"));
        String categoryStr = trim(request.getParameter("id_category"));
        String priceStr = trim(request.getParameter("price"));
        String quantityStr = trim(request.getParameter("quantity"));
        boolean status = request.getParameter("status") != null;

        String error = null;
        int idCategory = parseInt(categoryStr, -1);
        double price = parseDouble(priceStr, -1);
        int quantity = parseInt(quantityStr, -1);
        Part imagePart = null;
        try {
            imagePart = request.getPart("image");
        } catch (IllegalStateException ex) { // file larger than maxFileSize
            error = "Ảnh quá lớn (tối đa 5 MB).";
        }

        if (error == null) {
            if (name.length() < 2 || name.length() > 200) {
                error = "Tên món ăn phải từ 2 - 200 ký tự.";
            } else if (!categoryExists(idCategory)) {
                error = "Vui lòng chọn danh mục.";
            } else if (price < 0 || price > 1_000_000_000_000d) {
                error = "Giá phải là số >= 0.";
            } else if (quantity < 0 || quantity > 1_000_000) {
                error = "Số lượng phải là số nguyên >= 0.";
            } else if (imagePart == null || imagePart.getSize() == 0) {
                error = "Vui lòng chọn ảnh món ăn.";
            }
        }

        String imageName = null;
        if (error == null) {
            imageName = saveImage(imagePart);
            if (imageName == null) {
                error = "Ảnh phải là file png, jpg, gif hoặc webp.";
            }
        }

        if (error == null) {
            ProductDao dao = Database.getProductDao();
            int before = dao.findAll().size();
            dao.insert(idCategory, imageName, name, price, quantity, status);
            if (dao.findAll().size() <= before) { // ProductDao.insert only logs SQL errors
                error = "Không lưu được món ăn vào cơ sở dữ liệu, xem nhật ký máy chủ.";
            }
        }

        if (error != null) {
            request.setAttribute("error_product", error);
            request.setAttribute("p_name", name);
            request.setAttribute("p_category", categoryStr);
            request.setAttribute("p_price", priceStr);
            request.setAttribute("p_quantity", quantityStr);
            request.setAttribute("p_status", status);
            showForm(request, response);
            return;
        }
        request.getSession().setAttribute("product_message", "Đã thêm món ăn \"" + name + "\".");
        response.sendRedirect("addproduct");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("lstCategory", Database.getCategoryDao().findAll());
        request.setAttribute("title", "Thêm món ăn");
        request.getRequestDispatcher("/views/addproduct.jsp").forward(request, response);
    }

    private boolean categoryExists(int id) {
        for (Category c : Database.getCategoryDao().findAll()) {
            if (c.getId() == id) return true;
        }
        return false;
    }

    /** Saves the uploaded image and returns the stored file name, or null if rejected / failed. */
    private String saveImage(Part part) {
        String submitted = part.getSubmittedFileName();
        if (submitted == null) return null;
        String base = submitted.replace('\\', '/');
        base = base.substring(base.lastIndexOf('/') + 1);
        int dot = base.lastIndexOf('.');
        if (dot <= 0) return null;
        String ext = base.substring(dot + 1).toLowerCase(Locale.ROOT);
        if (!EXTENSIONS.contains(ext)) return null;
        String stem = base.substring(0, dot).replaceAll("[^A-Za-z0-9._ -]", "_").trim();
        if (stem.isEmpty()) stem = "product";

        String dirPath = getServletContext().getRealPath("/assets/images");
        if (dirPath == null) return null;
        File dir = new File(dirPath);
        if (!dir.isDirectory() && !dir.mkdirs()) return null;

        File sourceDir = findSourceImageDir(dir);

        String fileName = stem + "." + ext;
        if (new File(dir, fileName).exists() || (sourceDir != null && new File(sourceDir, fileName).exists())) {
            // never overwrite an existing product image
            fileName = stem + "_" + System.currentTimeMillis() + "." + ext;
        }
        File target = new File(dir, fileName);
        try (InputStream in = part.getInputStream()) {
            Files.copy(in, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            System.getLogger(AddProductServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
        if (sourceDir != null) { // keep the image in the project source too, so a clean build does not lose it
            try {
                Files.copy(target.toPath(), new File(sourceDir, fileName).toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException ex) {
                System.getLogger(AddProductServlet.class.getName()).log(System.Logger.Level.WARNING, (String) null, ex);
            }
        }
        return fileName;
    }

    /**
     * When running from a NetBeans build (<project>/build/web/assets/images), returns the
     * source folder <project>/web/assets/images if it exists; otherwise null.
     */
    private File findSourceImageDir(File deployedDir) {
        File webDir = deployedDir.getParentFile() == null ? null : deployedDir.getParentFile().getParentFile(); // .../web
        if (webDir == null || !"web".equals(webDir.getName()) || webDir.getParentFile() == null
                || !"build".equals(webDir.getParentFile().getName())) {
            return null;
        }
        File projectDir = webDir.getParentFile().getParentFile();
        if (projectDir == null) return null;
        File src = new File(projectDir, "web/assets/images");
        return src.isDirectory() ? src : null;
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }

    private static int parseInt(String s, int def) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return def;
        }
    }

    private static double parseDouble(String s, double def) {
        try {
            double d = Double.parseDouble(s);
            return Double.isNaN(d) || Double.isInfinite(d) ? def : d;
        } catch (Exception e) {
            return def;
        }
    }

    @Override
    public String getServletInfo() {
        return "Thêm món ăn";
    }
}
