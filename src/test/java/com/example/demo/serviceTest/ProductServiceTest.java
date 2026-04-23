package com.example.demo.serviceTest;

import com.example.demo.entity.products.Products;
import com.example.demo.entity.shoes.Shoes;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {


    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;


    @Test
    void shouldReturnProductById() {

        Products product = new Shoes();

        product.setId(1L);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Optional<Products> result = productService.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());

    }

    @Test
    void shouldDeleteProductById() {
        Long id = 1L;

        productService.removeProductById(id);

        verify(productRepository, times(1)).deleteById(1L);
    }


    @Test
    void shouldDecreaseQuantity() {

        Long id = 1L;
        int amount = 5;

        productService.ServiceDecreaseQuantity(id, amount);

        verify(productRepository, times(1)).decreaseQuantity(id, amount);
    }

}
