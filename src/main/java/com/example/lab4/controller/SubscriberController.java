package com.example.lab4.controller;

import com.example.lab4.dto.SubscriberDTO;
import com.example.lab4.model.Mailing;
import com.example.lab4.model.Subscriber;
import com.example.lab4.repository.SubscriberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/subscribers")
public class SubscriberController {

    private final SubscriberRepository subscriberRepository;

    @GetMapping("/dto")
    public List<SubscriberDTO> getAllSubscribersDTO() {
        return subscriberRepository.findAll().stream().map(sub -> {
            SubscriberDTO dto = new SubscriberDTO();
            dto.setId(sub.getId());
            dto.setUsername(sub.getUsername());
            dto.setEmail(sub.getEmail());
            dto.setName(sub.getName());
            dto.setMailings(
                    sub.getMailings().stream()
                            .map(Mailing::getSubject)
                            .toList()
            );
            return dto;
        }).toList();
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<SubscriberDTO> getSubscriberDTO(@PathVariable Long id) {
        return subscriberRepository.findById(id)
                .map(sub -> {
                    SubscriberDTO dto = new SubscriberDTO();
                    dto.setId(sub.getId());
                    dto.setUsername(sub.getUsername());
                    dto.setEmail(sub.getEmail());
                    dto.setName(sub.getName());
                    dto.setMailings(
                            sub.getMailings().stream()
                                    .map(Mailing::getSubject)
                                    .toList()
                    );
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Subscriber> findAll() {
        return subscriberRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscriber> findById(@PathVariable Long id) {
        return subscriberRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Subscriber save(@RequestBody Subscriber subscriber) {
        return subscriberRepository.save(subscriber);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscriber> update(@PathVariable Long id, @RequestBody Subscriber subscriber) {
        if (!subscriberRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        subscriber.setId(id);
        Subscriber updated = subscriberRepository.save(subscriber);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!subscriberRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        subscriberRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
