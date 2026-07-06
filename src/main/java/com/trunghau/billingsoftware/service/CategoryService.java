package com.trunghau.billingsoftware.service;

import com.trunghau.billingsoftware.io.CategoryRequest;
import com.trunghau.billingsoftware.io.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request);
    List<CategoryResponse> read();
}
