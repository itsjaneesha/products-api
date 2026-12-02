
package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Constructor Injection
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Search products by name
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(product -> product.toString()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    // Add product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Delete product
    public void deleteProduct(Long id) {
        repository.findById(id).ifPresent(product ->
                repository.delete(id));
    }

    // Get product summaries
    public List<String> getAllSummaries() {
        return repository.findAll().stream()
                .map(Product::toString)
                .collect(Collectors.toList());
    }
}
