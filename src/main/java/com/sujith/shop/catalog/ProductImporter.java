package com.sujith.shop.catalog;

import com.sujith.shop.product.Product;
import com.sujith.shop.product.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;

/** On first start, copies the FakeStore products into our own database. */
@Component
@ConditionalOnProperty(name = "shop.import", havingValue = "true")
public class ProductImporter implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(ProductImporter.class);

    private final ProductRepository repository;

    public ProductImporter(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return; // already imported
        }
        try {
            Product[] products = RestClient.create("https://fakestoreapi.com")
                    .get().uri("/products").retrieve().body(Product[].class);
            if (products == null) {
                return;
            }
            // Let our database assign the ids (1, 2, 3... on an empty table)
            Arrays.stream(products).forEach(p -> p.setId(null));
            repository.saveAll(Arrays.asList(products));
            log.info("Imported {} products", products.length);
        } catch (RestClientException ex) {
            log.warn("Could not import products: {}", ex.getMessage());
        }
    }
}
