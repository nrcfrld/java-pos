package hexchool.repositories;

import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import hexchool.models.Category;

public class CategoryRepository implements CrudRepository<Category> {
    private final Connection conn;

    public CategoryRepository(Connection conn) {
        this.conn = conn;
    }

    public ResultSet all(){
        try{
            String sql = "SELECT * FROM categories";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            return pstmt.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while fetching categories", e);
        }
    }

    public void add(Category category) {
        try{
            String sql = "INSERT INTO categories (name, code) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, category.getName());
            pstmt.setString(2, category.getCode());
            pstmt.executeUpdate();
        }catch (Exception e) {
            throw new RuntimeException("Error occurred while adding category", e);
        }
    }

    public void delete(int id) {
        try{

        }catch (Exception e) {
            throw new RuntimeException("Error occurred while deleting category", e);
        }
    }

    public void update(int id, Category category) {
        try{

        }catch (Exception e) {
            throw new RuntimeException("Error occurred while updating category", e);
        }
    }
}
