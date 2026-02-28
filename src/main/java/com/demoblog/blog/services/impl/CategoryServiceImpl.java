package com.demoblog.blog.services.impl;

import com.demoblog.blog.domain.entities.Category;
import com.demoblog.blog.repositories.CategoryRepository;
import com.demoblog.blog.services.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    @Transactional
    public Category createCategory(Category category) {
        if(categoryRepository.existsByNameIgnoreCase(category.getName())){
            throw new IllegalArgumentException("Category with name '" + category.getName() + "' already exists.");
        }
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(UUID id) {
        Optional<Category> category = categoryRepository.findById(id);
         if(category.isPresent()){
             if(!category.get().getPosts().isEmpty()){
                 throw new IllegalStateException("Cannot delete category with associated posts.");
             }
             categoryRepository.deleteById(id);
         }
    }
}
