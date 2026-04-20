package com.example.demo.controller;

import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.sweater.SweaterSize;
import com.example.demo.service.SweaterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sweaters")
public class SweaterController {


    private final SweaterService service;

    public SweaterController(SweaterService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sweater> allSweaters() {
        return service.getAllSweaters();
    }


    @GetMapping("/bySize/{size}")
    public List<Sweater> getSweaterBySize(@PathVariable SweaterSize size) {
        return service.getSweatersBySize(size);
    }

    @GetMapping("/byAvailability/{availability}")
    public List<Sweater> getSweaterAvailability(@PathVariable Boolean availability) {
        return service.getSweaterByAvailability(availability);
    }


}
