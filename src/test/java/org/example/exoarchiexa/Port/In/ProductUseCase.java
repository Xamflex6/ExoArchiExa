package org.example.exoarchiexa.Port.In;

import org.example.exoarchiexa.Domain.Model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductUseCase {

    Optional<List<Product>> getAllProducts();
    Optional<Product> getProductById(Integer id);
}

