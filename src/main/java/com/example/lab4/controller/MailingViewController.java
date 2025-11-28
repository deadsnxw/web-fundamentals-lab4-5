package com.example.lab4.controller;

import com.example.lab4.model.Mailing;
import com.example.lab4.model.Subscriber;
import com.example.lab4.repository.SubscriberRepository;
import com.example.lab4.service.MailingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequiredArgsConstructor
@RequestMapping("/mailings")
public class MailingViewController {

    private final MailingService mailingService;
    private final SubscriberRepository subscriberRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("mailings", mailingService.getAll());
        return "mailing-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        Mailing mailing = new Mailing();
        model.addAttribute("mailing", mailing);
        model.addAttribute("subscribers", subscriberRepository.findAll());
        return "mailing-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Mailing mailing = mailingService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mailing not found with id " + id));

        model.addAttribute("mailing", mailing);
        model.addAttribute("subscribers", subscriberRepository.findAll());
        return "mailing-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Mailing mailing,
                       @RequestParam(required = false) Set<Long> subscribers) {

        if (subscribers != null && !subscribers.isEmpty()) {
            Set<Subscriber> subscriberSet = new HashSet<>(subscriberRepository.findAllById(subscribers));

            for (Subscriber subscriber : subscriberSet) {
                subscriber.getMailings().add(mailing);
            }

            mailing.setSubscribers(subscriberSet);
        } else {
            mailing.setSubscribers(new HashSet<>());
        }

        mailingService.save(mailing);
        return "redirect:/mailings";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        mailingService.delete(id);
        return "redirect:/mailings";
    }
}
