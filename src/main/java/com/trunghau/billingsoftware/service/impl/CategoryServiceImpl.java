package com.trunghau.billingsoftware.service.impl;

import com.trunghau.billingsoftware.entity.CategoryEntity;
import com.trunghau.billingsoftware.io.CategoryRequest;
import com.trunghau.billingsoftware.io.CategoryResponse;
import com.trunghau.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    @Override
    public CategoryResponse add(CategoryRequest request) {
        CategoryEntity newEntity = convertToEntity(request);
    }

    private CategoryEntity convertToEntity(CategoryRequest request) {

    }
}
