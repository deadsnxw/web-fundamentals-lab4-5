package com.example.lab4.service;

import com.example.lab4.model.Mailing;
import com.example.lab4.repository.MailingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MailingService {

    private final MailingRepository mailingRepository;

    public List<Mailing> getAll() {
        return mailingRepository.findAll();
    }

    public Optional<Mailing> getById(Long id) {
        return mailingRepository.findById(id);
    }

    public Mailing save(Mailing mailing) {
        return mailingRepository.save(mailing);
    }

    public void delete(Long id) {
        mailingRepository.deleteById(id);
    }
}
