package com.dao;

import com.dto.CategoryDto;

import java.util.List;

public interface ProductDao {
    public List<CategoryDto> getCategoryWiseCount();
}
