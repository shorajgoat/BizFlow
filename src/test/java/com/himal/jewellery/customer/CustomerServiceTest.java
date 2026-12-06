package com.himal.jewellery.customer;

import com.himal.jewellery.exception.CustomerNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    private CustomerService service;

    @BeforeEach
    void setUp() {
        service = new CustomerService();
        ReflectionTestUtils.setField(service, "customerRepository", customerRepository);
    }

    @Test
    void settleDueRejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> service.settleDue(1L, new BigDecimal("-1.00")));
        verifyNoInteractions(customerRepository);
    }

    @Test
    void settleDueRejectsAmountAboveOutstandingBalance() {
        Customer customer = new Customer("Alice", "123", "Kathmandu");
        customer.setDueAmount(new BigDecimal("100.00"));
        when(customerRepository.findWithLockById(1L)).thenReturn(Optional.of(customer));

        assertThrows(IllegalArgumentException.class,
                () -> service.settleDue(1L, new BigDecimal("101.00")));
    }

    @Test
    void settleDueUpdatesLockedCustomer() {
        Customer customer = new Customer("Alice", "123", "Kathmandu");
        customer.setDueAmount(new BigDecimal("100.00"));
        when(customerRepository.findWithLockById(1L)).thenReturn(Optional.of(customer));
        when(customerRepository.save(customer)).thenReturn(customer);

        CustomerResponseDto result = service.settleDue(1L, new BigDecimal("40.00"));

        assert customer.getDueAmount().compareTo(new BigDecimal("60.00")) == 0;
        verify(customerRepository).save(customer);
    }
}
