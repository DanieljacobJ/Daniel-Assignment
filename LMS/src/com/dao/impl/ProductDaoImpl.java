package com.dao.impl;

import com.dao.ProductDao;
import com.dto.CategoryDto;
import com.repository.ProductRepository;

import java.util.List;

public class ProductDaoImpl implements ProductDao {
    ProductRepository productRepository = new ProductRepository();

    @Override
    public List<CategoryDto> getCategoryWiseCount() {
        return productRepository.noOfItemsPerCat();
    }
}
