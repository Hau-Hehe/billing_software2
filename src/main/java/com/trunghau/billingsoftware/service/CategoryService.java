package com.trunghau.billingsoftware.service;

import com.trunghau.billingsoftware.io.CategoryRequest;
import com.trunghau.billingsoftware.io.CategoryResponse;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request);
}
