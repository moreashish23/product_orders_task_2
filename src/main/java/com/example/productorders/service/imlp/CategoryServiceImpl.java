package com.example.productorders.service.imlp;

import com.example.productorders.entity.Category;
import com.example.productorders.repository.CategoryRepository;
import com.example.productorders.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository categoryRepo;

    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }
}

