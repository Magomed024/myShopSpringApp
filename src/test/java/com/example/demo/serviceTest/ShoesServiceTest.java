package com.example.demo.serviceTest;

import com.example.demo.entity.shoes.Shoes;
import com.example.demo.repository.ShoesRepository;
import com.example.demo.service.ShoesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShoesServiceTest {

    @Mock
    private ShoesRepository repository;

    @InjectMocks
    private ShoesService service;

    @Test
    void shouldReturnById() {

        Shoes shoes = new Shoes();
        shoes.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(shoes));

        Shoes result = service.getShoesById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void shouldThrowIfShoesNotFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> service.getShoesById(1L));
    }

    @Test
    void shouldSaveShoes() {

        Shoes shoes = new Shoes();
        shoes.setId(1L);

        when(repository.save(shoes))
                .thenReturn(shoes);

        Shoes result = service.getCreateAtShoes(shoes);

        assertNotNull(result);
        verify(repository).save(shoes);

    }

    @Test
    void shouldDeleteShoesById() {
        service.removeShoesById(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldFindByPrice() {
        when(repository.findByPrice(100.0)).thenReturn(List.of(new Shoes()));

        List<Shoes> result = service.getAllShoesByPrice(100.0);

        assertEquals(1, result.size());

    }


    @Test
    void shouldFindBySize() {

        when(repository.findBySize(42.0))
                .thenReturn(List.of(new Shoes()));

        List<Shoes> result = service.getAllShoesBySize(42.0);

        assertEquals(1, result.size());
    }

}