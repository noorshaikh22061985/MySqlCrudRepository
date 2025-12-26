package com.toy.demo.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.toy.demo.entity.Toy;
import com.toy.demo.service.ToyService;

@RestController
@RequestMapping("/toys")
public class ToyController {

    private final ToyService toyService;

    public ToyController(ToyService toyService) {
        this.toyService = toyService;
    }

    @PostMapping
    public Toy createToy(@RequestBody Toy toy) {
        return toyService.addToy(toy);
    }

    @GetMapping
    public List<Toy> getAllToys() {
        return toyService.getAllToys();
    }

    @GetMapping("/{id}")
    public Toy getToy(@PathVariable Long id) {
        return toyService.getToyById(id);
    }

    @PutMapping("/{id}")
    public Toy updateToy(@PathVariable("id") Long toyId, @RequestBody Toy toy) {
        return toyService.updateToy(toyId, toy);
    }

    @DeleteMapping("/{id}")
    public String deleteToy(@PathVariable("id") Long toyId) {
        toyService.deleteToy(toyId);
        return "Toy deleted successfully";
    }

}
