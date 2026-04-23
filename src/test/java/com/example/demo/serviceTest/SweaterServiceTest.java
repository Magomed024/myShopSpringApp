package com.example.demo.serviceTest;

import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.sweater.SweaterSize;
import com.example.demo.repository.SweaterRepository;
import com.example.demo.service.SweaterService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SweaterServiceTest {


    @Mock
    private SweaterRepository sweaterRepository;

    @InjectMocks
    private SweaterService service;


    @Test
    void shouldReturnSweaterById() {

        Sweater sweater = new Sweater();
        Long id = 1L;

        sweater.setId(id);

        when(sweaterRepository.findById(id)).thenReturn(Optional.of(sweater));

        Optional<Sweater> result = service.sweaterById(id);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void shouldDeleteSweaterById() {

        service.removeSweaterById(1L);

        verify(sweaterRepository, times(1)).deleteById(1L);

    }

    @Test
    void shouldSaveSweater() {
        Sweater sweater = new Sweater();
        sweater.setId(1L);

        when(sweaterRepository.save(sweater)).thenReturn(sweater);

        Sweater result = service.addSweater(sweater);

        assertNotNull(result);
        verify(sweaterRepository, times(1)).save(result);
    }


    @Test
    void shouldFindBySize() {

        when(sweaterRepository.findBySize(SweaterSize.M))
                .thenReturn(List.of(new Sweater()));

        List<Sweater> result = service.getSweatersBySize(SweaterSize.M);

        assertEquals(1, result.size());
        verify(sweaterRepository).findBySize(SweaterSize.M);

    }


}
