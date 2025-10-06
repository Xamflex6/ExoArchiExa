package org.example.exoarchiexa.Domain.Service;

import lombok.AllArgsConstructor;
import org.example.exoarchiexa.Domain.Model.Product;
import org.example.exoarchiexa.Port.In.ProductUseCase;
import org.example.exoarchiexa.Port.Out.ProductPort;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class ProductService implements ProductUseCase {

    private ProductPort productPort;


    @Override
    public Optional<List<Product>> getAllProducts() {
        return productPort.findAllProducts();
    }

    @Override
    public Optional<Product> getProductById(Integer id) {
        return productPort.findProductById(id);
    }
}

