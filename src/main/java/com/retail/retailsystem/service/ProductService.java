package com.retail.retailsystem.service;

import com.retail.retailsystem.dao.ProductMapper;
import com.retail.retailsystem.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    public List<Product> list() {
        return productMapper.list();
    }

    public void apply(Product product) {
        // 价格为负数时抛出异常
        if (product.getPrice() != null && product.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("价格不能为负数");
        }

        if (product.getId() == null) {
            productMapper.insert(product);
        } else {
            // 如果需要修改，可以在这里加update方法
        }
    }

    public void delete(Long id) {
        productMapper.deleteById(id);
    }
}