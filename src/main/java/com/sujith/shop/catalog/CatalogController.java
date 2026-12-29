package com.sujith.shop.catalog;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

/** Reads sample products from fakestoreapi.com. Nothing is saved locally. */
@RestController
@RequestMapping("/api/fakestore/products")
public class CatalogController {

    private final RestClient client = RestClient.create("https://fakestoreapi.com");

    @GetMapping
    public Object all() {
        return fetch("/products");
    }

    @GetMapping("/{id}")
    public Object one(@PathVariable int id) {
        return fetch("/products/" + id);
    }

    private Object fetch(String path) {
        Object body;
        try {
            body = client.get().uri(path).retrieve().body(Object.class);
        } catch (RestClientException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "FakeStore API is unavailable");
        }
        if (body == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        return body;
    }
}
