
package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + id));
    }

    public Product getProductById(Long id) {
        return findById(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(product -> product.getName() != null
                        && product.getName().toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }

    public List<String> getAllSummaries() {
        return repository.findAll().stream()
                .map(Product::toString)
                .collect(Collectors.toList());
    }
}
