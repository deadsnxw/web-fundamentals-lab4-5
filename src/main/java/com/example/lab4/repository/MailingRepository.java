package com.example.lab4.repository;

import com.example.lab4.model.Mailing;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MailingRepository extends JpaRepository<Mailing, Long> {
    @Override
    @EntityGraph(attributePaths = "subscribers")
    List<Mailing> findAll();

    @Override
    @EntityGraph(attributePaths = "subscribers")
    Optional<Mailing> findById(Long id);
}
