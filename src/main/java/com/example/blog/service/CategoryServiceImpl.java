package com.example.blog.service;

import com.example.blog.entity.Category;
import com.example.blog.exception.CategoryNotFoundException;
import com.example.blog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryServiceImpl(CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
    }
    @Override
    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }
    @Override
    public Category getCategoryById(Long id){
        return categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFoundException("category is not found "+id));
    }

    @Override
    public Category createCategory(Category category){
        return categoryRepository.save(category);
    }


}
