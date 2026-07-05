package com.trunghau.billingsoftware.controller;

import com.trunghau.billingsoftware.io.CategoryResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @PostMapping
    public CategoryResponse addCategory(@RequestBody CategoryResponse request) {

    }

}
