package cl.prodi.practica.controller;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import cl.prodi.practica.dto.category.CategoryResponseDto;
import cl.prodi.practica.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    @PostMapping
    public ResponseEntity<CategoryResponseDto> addCategory(@RequestBody CategoryRequestDto categoryRequestDto){
        CategoryResponseDto categoryResponseDto = categoryService.create(categoryRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories(){
        List<CategoryResponseDto> categoryfound = categoryService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(categoryfound);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategoryByID(@PathVariable Long id){
        CategoryResponseDto categoryResponseDto = categoryService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(categoryResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> updateCategory
            (@PathVariable Long id, @RequestBody CategoryRequestDto categoryRequestDto){
         CategoryResponseDto categoryUpDated=categoryService.update(id,categoryRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(categoryUpDated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteCategoryByID(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
