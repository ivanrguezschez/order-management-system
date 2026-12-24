package com.irs.productservice.service;

import com.irs.productservice.dto.ProductRequest;
import com.irs.productservice.dto.ProductResponse;
import com.irs.productservice.entity.Product;
import com.irs.productservice.exception.DuplicateProductSkuException;
import com.irs.productservice.exception.ProductNotFoundException;
import com.irs.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ProductResponse createProduct(ProductRequest productRequest) {
        String sku = normalizeSku(productRequest.sku());
        if (productRepository.existsBySku(sku)) {
            throw new DuplicateProductSkuException("Producto con SKU " + sku + " ya existe");
        }
        Product product = new Product();
        product.setName(productRequest.name().trim());
        product.setSku(sku);
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        product.setStockQuantity(productRequest.stockQuantity());

        Product productSaved = this.productRepository.save(product);

        return mapToResponse(productSaved);
    }

    public List<ProductResponse> getAllProducts() {
        return this.productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponse getProductById(Long id) {
        Product product = findById(id);

        return mapToResponse(product);
    }

    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product product = findById(id);

        String sku = normalizeSku(productRequest.sku());
        if (productRepository.existsBySkuAndIdNot(sku,id)) {
            throw new DuplicateProductSkuException("Producto con SKU " + sku + " ya existe");
        }
        product.setName(productRequest.name().trim());
        product.setSku(productRequest.sku());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        product.setStockQuantity(productRequest.stockQuantity());
        Product updatedProduct = this.productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }

    private Product findById(Long id) {
        return this.productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException("Producto con id " + id + " no encontrado"));
    }

    private String normalizeSku(String sku) {
        return sku.trim().toUpperCase(Locale.ROOT);
    }

    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity()
        );
    }
}
