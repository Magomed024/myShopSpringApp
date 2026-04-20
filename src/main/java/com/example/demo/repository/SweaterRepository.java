package com.example.demo.repository;

import com.example.demo.entity.sweater.Sweater;
import com.example.demo.entity.sweater.SweaterSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SweaterRepository extends JpaRepository<Sweater,Long> {

    void deleteById(Long id);

    List<Sweater> findBySize(SweaterSize size);

    List<Sweater> findByAvailability(Boolean availability);
}
