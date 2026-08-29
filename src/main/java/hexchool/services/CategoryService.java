package hexchool.services;

import java.sql.ResultSet;
import hexchool.repositories.CategoryRepository;
import hexchool.models.Category;

public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public ResultSet getAllCategories(){
        return categoryRepository.all();
    }

    public void addCategory(Category category){
        categoryRepository.add(category);
    }
}
