package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Converts a Product entity into a ProductDTO.
     * Normalizes category formatting while preserving null safety.
     */
    private ProductDTO convertToDTO(Product product) {
        String category = product.getCategory() == null ? null : product.getCategory().trim();

        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                category,
                product.isAvailable()
        );
    }

    /**
     * Normalizes string values for case-insensitive comparisons.
     */
    private static String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
    }

    /**
     * Retrieves all products as DTOs.
     *
     * @return list of all products
     */
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    /**
     * Returns products whose prices fall within the given inclusive range.
     *
     * @param min minimum price (inclusive)
     * @param max maximum price (inclusive)
     * @return list of products within the price range
     * @throws IllegalArgumentException if min is greater than max
     */
    public List<ProductDTO> getProductsByPriceRange(double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("min price must be <= max price");
        }

        return productRepository.findAll().stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .map(this::convertToDTO)
                .toList();
    }

    /**
     * Returns products matching the given category.
     * Comparison is case-insensitive and ignores leading/trailing whitespace.
     *
     * @param category category to filter by
     * @return list of products matching the category
     */
    public List<ProductDTO> getProductsByCategory(String category) {
        String needle = normalize(category);
        if (needle.isBlank()) {
            return List.of();
        }

        return productRepository.findAll().stream()
                .filter(p -> normalize(p.getCategory()).equals(needle))
                .map(this::convertToDTO)
                .toList();
    }

    /**
     * Returns products filtered by availability status.
     *
     * @param available availability flag
     * @return list of products with the given availability status
     */
    public List<ProductDTO> getProductsByAvailability(boolean available) {
        return productRepository.findAll().stream()
                .filter(p -> p.isAvailable() == available)
                .map(this::convertToDTO)
                .toList();
    }
}
