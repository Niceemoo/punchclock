package ch.zli.m223.service;

import ch.zli.m223.model.Category;
import ch.zli.m223.repository.CategoryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class CategoryService {

    @Inject
    CategoryRepository categoryRepository;

    /**
     * Alle Kategorien abfragen.
     */
    public List<Category> findAll() {
        return categoryRepository.listAll();
    }

    /**
     * Eine Kategorie nach ID abfragen.
     */
    public Category findById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Neue Kategorie erstellen.
     */
    @Transactional
    public Category createCategory(Category category) {
        categoryRepository.persist(category);
        return category;
    }

    /**
     * Kategorie bearbeiten.
     */
    @Transactional
    public Category updateCategory(Long id, Category category) {
        Category existingCategory = categoryRepository.findById(id);
        if (existingCategory == null) {
            return null;
        }
        existingCategory.setTitle(category.getTitle());
        return existingCategory;
    }

    /**
     * Kategorie löschen.
     */
    @Transactional
    public boolean deleteCategory(Long id) {
        return categoryRepository.deleteById(id);
    }
}

