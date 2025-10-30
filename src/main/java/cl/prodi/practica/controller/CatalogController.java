
package cl.prodi.practica.controller;

import cl.prodi.practica.dto.ProductRequestDto;
import cl.prodi.practica.dto.ProductResponseDto;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogo")
@RequiredArgsConstructor
public class CatalogController {

    private final CatalogService catalogService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> save(@RequestBody ProductRequestDto productRequestDto) {
        ProductResponseDto productResponseDto = catalogService.create(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        catalogService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getallproducts() {
        List<ProductResponseDto> productsfounded = catalogService.findAll();
        return ResponseEntity.ok(productsfounded);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getproductid(@PathVariable Long id) {
        ProductResponseDto productResponseDto = catalogService.findById(id);
        return ResponseEntity.ok(productResponseDto);
    }

    @PutMapping("/{id}")
    public ProductEntity update(@PathVariable("id") Long id,@RequestBody ProductRequestDto productRequestDto) {
        return catalogService.update(id,productRequestDto);
    }
}

