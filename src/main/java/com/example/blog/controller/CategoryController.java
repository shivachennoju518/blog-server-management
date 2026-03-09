package com.example.blog.controller;
import com.example.blog.entity.Category;
import com.example.blog.service.CategoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;
     public CategoryController(CategoryService categoryService){
         this.categoryService=categoryService;

     }
     @GetMapping()
    public List<Category> getAllCategory(){
         return categoryService.getAllCategory();
     }
     @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id){
         return categoryService.getCategoryById( id);
     }
     @PostMapping()
    public Category createCategory( @RequestBody Category category){
         return categoryService.createCategory(category);
     }
}
