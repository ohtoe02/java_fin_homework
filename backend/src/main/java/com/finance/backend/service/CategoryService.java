package com.finance.backend.service;

import com.finance.backend.dto.CategoryDto;
import com.finance.backend.model.Category;
import com.finance.backend.model.OperationType;
import com.finance.backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryDto> getAll() {
        return categoryRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public CategoryDto create(CategoryDto dto) {
        Category category = Category.builder()
                .name(dto.getName())
                .type(dto.getType())
                .build();
        return mapToDto(categoryRepository.save(category));
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    public CategoryDto update(Long id, CategoryDto dto) {
        Category category = categoryRepository.findById(id).orElseThrow();
        category.setName(dto.getName());
        category.setType(dto.getType());
        return mapToDto(categoryRepository.save(category));
    }

    private CategoryDto mapToDto(Category c) {
        return CategoryDto.builder()
                .id(c.getId())
                .name(c.getName())
                .type(c.getType())
                .build();
    }
}
