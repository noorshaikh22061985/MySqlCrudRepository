package com.toy.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.toy.demo.entity.Toy;

public interface ToyRepository extends JpaRepository<Toy, Long> {
}
