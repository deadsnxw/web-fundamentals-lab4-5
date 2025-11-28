package com.example.lab4.controller;

import com.example.lab4.dto.MailingDTO;
import com.example.lab4.model.Mailing;
import com.example.lab4.model.Subscriber;
import com.example.lab4.service.MailingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mailings")
public class MailingController {

    private final MailingService mailingService;

    @GetMapping("/dto")
    public List<MailingDTO> getAllMailingsDTO() {
        return mailingService.getAll().stream().map(mailing -> {
            MailingDTO dto = new MailingDTO();
            dto.setId(mailing.getId());
            dto.setSubject(mailing.getSubject());
            dto.setContent(mailing.getContent());
            dto.setSendDate(mailing.getSendDate() != null ? mailing.getSendDate().toString() : null);
            dto.setSubscribers(
                    mailing.getSubscribers().stream()
                            .map(Subscriber::getName)
                            .toList()
            );
            return dto;
        }).toList();
    }

    @GetMapping("/dto/{id}")
    public MailingDTO getMailingDTO(@PathVariable Long id) {
        Mailing mailing = mailingService.getById(id).orElseThrow();
        MailingDTO dto = new MailingDTO();
        dto.setId(mailing.getId());
        dto.setSubject(mailing.getSubject());
        dto.setContent(mailing.getContent());
        dto.setSendDate(mailing.getSendDate() != null ? mailing.getSendDate().toString() : null);
        dto.setSubscribers(
                mailing.getSubscribers().stream()
                        .map(Subscriber::getName)
                        .toList()
        );
        return dto;
    }

    @GetMapping
    public List<Mailing> getAll() {
        return mailingService.getAll();
    }

    @GetMapping("/{id}")
    public Mailing getById(@PathVariable Long id) {
        return mailingService.getById(id).orElseThrow();
    }

    @PostMapping
    public Mailing create(@RequestBody Mailing mailing) {
        return mailingService.save(mailing);
    }

    @PutMapping("/{id}")
    public Mailing update(@PathVariable Long id, @RequestBody Mailing mailing) {
        mailing.setId(id);
        return mailingService.save(mailing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        mailingService.delete(id);
    }
}
