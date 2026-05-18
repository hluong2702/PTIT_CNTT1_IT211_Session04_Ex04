package org.example.ptit_cntt1_it211_session04_ex04.controller;

import org.example.ptit_cntt1_it211_session04_ex04.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private static final Map<String, Product> PRODUCT_DB = new HashMap<>(Map.of(
            "P001", new Product("P001", "Laptop Dell XPS",   "Electronics", 29990000, 15),
            "P002", new Product("P002", "Chuột Logitech MX", "Accessories",  1290000, 50),
            "P003", new Product("P003", "Bàn phím Keychron", "Accessories",  2490000, 30)
    ));

    @GetMapping
    public ResponseEntity<Collection<Product>> getAllProducts() {
        return ResponseEntity.ok(PRODUCT_DB.values());
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product request) {
        String newId = "P" + String.format("%03d", PRODUCT_DB.size() + 1);
        request.setProductId(newId);
        PRODUCT_DB.put(newId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product request) {

        // Kiểm tra tồn tại
        if (!PRODUCT_DB.containsKey(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "error",     "Product not found",
                            "productId", productId,
                            "message",   "Không tìm thấy sản phẩm với ID: " + productId
                    ));
        }

        // Luôn dùng productId từ @PathVariable, bỏ qua nếu client truyền ID trong body
        // → tránh lỗi logic khi client truyền ID không khớp
        request.setProductId(productId);
        PRODUCT_DB.put(productId, request);

        return ResponseEntity.ok(request);
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<Map<String, String>> deleteProduct(
            @PathVariable String productId) {

        // Kiểm tra tồn tại trước khi xóa
        if (!PRODUCT_DB.containsKey(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "error",     "Product not found",
                            "productId", productId,
                            "message",   "Không tìm thấy sản phẩm với ID: " + productId
                    ));
        }

        // Lưu tên sản phẩm trước khi xóa để đưa vào message xác nhận
        String deletedName = PRODUCT_DB.get(productId).getName();
        PRODUCT_DB.remove(productId);

        return ResponseEntity.ok(Map.of(
                "message",   "Xóa sản phẩm thành công",
                "productId", productId,
                "name",      deletedName
        ));
    }
}