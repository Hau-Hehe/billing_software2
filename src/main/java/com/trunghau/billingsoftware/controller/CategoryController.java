package com.trunghau.billingsoftware.controller;

import com.trunghau.billingsoftware.io.CategoryRequest;
import com.trunghau.billingsoftware.io.CategoryResponse;
import com.trunghau.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(@RequestBody CategoryRequest request) {
        return categoryService.add(request);
    }

    public List<CategoryResponse> fetchCategories() {
        return categoryService.read();
    }
}
