package com.example.demo.service;

import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.sweater.SweaterSize;
import com.example.demo.repository.SweaterRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class SweaterService {

    private final SweaterRepository repository;


    public SweaterService(SweaterRepository repository) {
        this.repository = repository;
    }

    public List<Sweater> getAllSweaters() {
        return repository.findAll();
    }


    public Optional<Sweater> sweaterById(Long id) {

        return repository.findById(id);
    }

    public void removeSweaterById(Long id) {
        repository.deleteById(id);
    }

    public Sweater addSweater(Sweater sweater) {
        return repository.save(sweater);
    }


    public List<Sweater> getSweatersBySize(SweaterSize size) {
        return repository.findBySize(size);
    }

    public List<Sweater> getSweaterByAvailability(Boolean availability) {
        return repository.findByAvailability(availability);
    }

}
