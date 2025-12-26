package com.toy.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.toy.demo.entity.Toy;
import com.toy.demo.repository.ToyRepository;

@Service
public class ToyService {

    private final ToyRepository toyRepository;

    public ToyService(ToyRepository toyRepository) {
        this.toyRepository = toyRepository;
    }

    // CREATE
    public Toy addToy(Toy toy) {
        return toyRepository.save(toy);
    }

    // READ ALL
    public List<Toy> getAllToys() {
        return toyRepository.findAll();
    }

    // READ BY ID
    public Toy getToyById(Long id) {
        return toyRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Toy updateToy(Long id, Toy toy) {
        toy.setToyId(id);
        return toyRepository.save(toy);
    }

    // DELETE
    public void deleteToy(Long toyId) {
        Toy existing = toyRepository.findById(toyId)
            .orElseThrow(() -> new RuntimeException("Toy not found"));
        toyRepository.delete(existing);
    }


}
