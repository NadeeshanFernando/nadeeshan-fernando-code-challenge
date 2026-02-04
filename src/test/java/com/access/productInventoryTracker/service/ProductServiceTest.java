package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductService productService;

    private List<Product> mockProducts;

    @BeforeEach
    void setupData() {
        mockProducts = List.of(
                new Product(1L, "Laptop", 1500.0, "Electronics", true),
                new Product(2L, "Smartphone", 800.0, "Electronics", false),
                new Product(3L, "Coffee Maker", 100.0, "Home Appliances", true),
                new Product(4L, "Blender", 150.0, "Home Appliances", true),
                new Product(5L, "T-Shirt", 30.0, "Apparel", true),
                new Product(6L, "Jeans", 45.0, "Apparel", true),
                new Product(7L, "Desk Lamp", 89.99, "Home Appliances", false),
                new Product(8L, "Wall Art", 120.0, "Home Decor", true),
                new Product(9L, "Sneakers", 75.0, "Apparel", true),
                new Product(10L, "Wristwatch", 250.0, "Accessories", false),
                new Product(11L, "Backpack", 60.0, "Accessories", true),
                new Product(12L, "Microwave Oven", 99.0, "Home Appliances", false),
                new Product(13L, "Floor Rug", 150.0, "Home Decor", true),
                new Product(14L, "Speaker", 300.0, "Electronics", true),
                new Product(15L, "E-reader", 200.0, "Electronics", false),
                new Product(16L, "Gaming Console", 499.99, "Electronics", true),
                new Product(17L, "Office Chair", 220.0, "Office Supplies", true),
                new Product(18L, "Pen Set", 29.99, "Office Supplies", true),
                new Product(19L, "Mountain Bike", 489.0, "Outdoor", true),
                new Product(20L, "Camping Tent", 270.0, "Outdoor", false)
        );
    }

    @Test
    void getProductsByCategory_shouldMatchIgnoringCaseAndSpaces() {
        when(productRepository.findAll()).thenReturn(mockProducts);

        List<ProductDTO> result = productService.getProductsByCategory("electronics");
        assertTrue(result.size() >= 1);
    }

    @Test
    void getProductsByCategory_shouldReturnEmptyWhenCategoryMissing() {
        when(productRepository.findAll()).thenReturn(mockProducts);

        List<ProductDTO> result = productService.getProductsByCategory("NonExisting");
        assertEquals(0, result.size());
    }

    @Test
    void getProductsByCategory_shouldReturnEmptyWhenCategoryBlank() {
        assertEquals(0, productService.getProductsByCategory("  ").size());
        assertEquals(0, productService.getProductsByCategory(null).size());
    }

    @Test
    void getProductsByPriceRange_shouldReturnProductsWithinInclusiveRange() {
        when(productRepository.findAll()).thenReturn(mockProducts);

        List<ProductDTO> result = productService.getProductsByPriceRange(100.0, 200.0);
        assertTrue(result.stream().allMatch(p -> p.getPrice() >= 100.0 && p.getPrice() <= 200.0));
    }

    @Test
    void getProductsByPriceRange_shouldThrowWhenMinGreaterThanMax() {
        assertThrows(IllegalArgumentException.class,
                () -> productService.getProductsByPriceRange(200.0, 100.0));
    }

    @Test
    void getProductsByAvailability_shouldReturnOnlyAvailableProducts() {
        when(productRepository.findAll()).thenReturn(mockProducts);

        List<ProductDTO> result = productService.getProductsByAvailability(true);
        assertTrue(result.stream().allMatch(ProductDTO::isAvailable));
    }

    @Test
    void getAllProducts_shouldReturnDtosForAllProducts() {
        when(productRepository.findAll()).thenReturn(mockProducts);

        List<ProductDTO> result = productService.getAllProducts();
        assertEquals(mockProducts.size(), result.size());
    }
}