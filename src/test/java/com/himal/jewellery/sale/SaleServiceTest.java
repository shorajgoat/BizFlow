package com.himal.jewellery.sale;

import com.himal.jewellery.customer.CustomerRepository;
import com.himal.jewellery.exception.InsufficientStockException;
import com.himal.jewellery.product.Product;
import com.himal.jewellery.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaleServiceTest {

    @Mock private SaleRepository saleRepository;
    @Mock private ProductRepository productRepository;
    @Mock private CustomerRepository customerRepository;

    private SaleService service;

    @BeforeEach
    void setUp() {
        service = new SaleService();
        ReflectionTestUtils.setField(service, "saleRepository", saleRepository);
        ReflectionTestUtils.setField(service, "productRepository", productRepository);
        ReflectionTestUtils.setField(service, "customerRepository", customerRepository);
    }

    @Test
    void rejectsInsufficientStockBeforeCreatingSale() {
        Product product = new Product();
        product.setName("Ring");
        product.setStock(1);
        when(productRepository.findWithLockById(10L)).thenReturn(Optional.of(product));

        SaleRequestDto request = new SaleRequestDto();
        request.setPaymentMethod("CASH");
        SaleItemRequestDto item = new SaleItemRequestDto();
        item.setProductId(10L);
        item.setQuantity(2);
        request.setItems(List.of(item));

        assertThrows(InsufficientStockException.class, () -> service.completeSale(request));
    }
}
