package store.product;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

public interface ProductController {

    @PostMapping("/products")
    ResponseEntity<Void> create(
        @RequestBody @Valid ProductIn in
    );

    @PutMapping("/products/{id}")
    ResponseEntity<Void> update(
        @PathVariable String id,
        @RequestBody @Valid ProductIn in
    );

    @DeleteMapping("/products/{id}")
    ResponseEntity<Void> delete(
        @PathVariable String id
    );

    @GetMapping("/products")
    ResponseEntity<List<ProductOut>> findAll(
        @RequestParam(required = false) String name
    );

    @GetMapping("/products/{id}")
    ResponseEntity<ProductOut> findById(
        @PathVariable String id
    );

    @GetMapping("/products/health-check")
    ResponseEntity<Void> healthCheck();
}