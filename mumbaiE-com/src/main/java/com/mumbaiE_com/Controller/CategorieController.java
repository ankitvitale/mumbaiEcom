package com.mumbaiE_com.Controller;

import com.mumbaiE_com.DTO.CategoryDto.CategoryDTO;
import com.mumbaiE_com.Entity.Categories;
import com.mumbaiE_com.Service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategorieController {

    @Autowired
    private CategorieService categorieService;
    @PostMapping("/add")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody Categories categories){
        CategoryDTO saveCategoryDTO=categorieService.createCategory(categories);
        return  new ResponseEntity<CategoryDTO>(saveCategoryDTO, HttpStatus.CREATED);
    }

    @GetMapping("/All")
//  @PreAuthorize("hasAnyRole('Admin','User')")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        return ResponseEntity.ok(categorieService.getAllCategories());
    }

    @GetMapping("/get/{id}")
   // @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(categorieService.getCategoryById(id));
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long id,  @RequestBody Categories categories) {
        CategoryDTO updatedCategory = categorieService.updateCategory(id, categories);
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categorieService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
