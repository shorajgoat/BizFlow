package com.himal.jewellery.category;

import com.himal.jewellery.exception.DuplicateCategoryException;
import com.himal.jewellery.exception.CategoryNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    private CategoryService service;

    @BeforeEach
    void setUp() {
        service = new CategoryService();
        ReflectionTestUtils.setField(service, "categoryRepo", categoryRepository);
    }

    @Test
    void updateCategoryPersistsTheNewName() {
        Category category = new Category("Old name");
        category.setId(1L);
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryRepository.findByName("New name")).thenReturn(Optional.empty());
        when(categoryRepository.save(category)).thenReturn(category);

        CategoryResponseDto response = service.updateCategory(1L, categoryRequest("New name"));

        assertEquals("New name", response.getName());
        verify(categoryRepository).save(category);
    }

    @Test
    void updateCategoryRejectsDuplicateNames() {
        Category category = new Category("Old name");
        category.setId(1L);
        Category duplicate = new Category("Taken");
        duplicate.setId(2L);
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryRepository.findByName("Taken")).thenReturn(Optional.of(duplicate));

        assertThrows(DuplicateCategoryException.class,
                () -> service.updateCategory(1L, categoryRequest("Taken")));
        verify(categoryRepository, never()).save(any());
    }

    @Test
    void updateCategoryRejectsUnknownCategory() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CategoryNotFoundException.class,
                () -> service.updateCategory(1L, categoryRequest("New name")));
        verify(categoryRepository, never()).save(any());
    }

    private CategoryRequestDto categoryRequest(String name) {
        CategoryRequestDto request = new CategoryRequestDto();
        request.setName(name);
        return request;
    }
}
