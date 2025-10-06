package org.example.exoarchiexa.Port.Out;

import org.example.exoarchiexa.Domain.Model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductPort {

    public Optional<List<Product>> findAllProducts();
    public Optional<Product> findProductById(Integer id);
}

