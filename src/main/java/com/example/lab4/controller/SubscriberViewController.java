package com.example.lab4.controller;

import com.example.lab4.model.Subscriber;
import com.example.lab4.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subscribers")
public class SubscriberViewController {

    @Autowired
    private SubscriberRepository subscriberRepository;

    @GetMapping("/list")
    public String listSubscribers(Model model) {
        model.addAttribute("subscribers", subscriberRepository.findAll());
        return "subscribers-list";
    }

    @GetMapping("/new")
    public String newSubscriber(Model model) {
        model.addAttribute("subscriber", new Subscriber());
        return "subscriber-form";
    }

    @GetMapping("/edit/{id}")
    public String editSubscriber(@PathVariable Long id, Model model) {
        Subscriber subscriber = subscriberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscriber not found"));
        model.addAttribute("subscriber", subscriber);
        return "subscriber-form";
    }

    @PostMapping("/save")
    public String saveSubscriber(@ModelAttribute Subscriber subscriber) {
        subscriberRepository.save(subscriber);
        return "redirect:/subscribers/list";
    }

    @PostMapping("/update/{id}")
    public String updateSubscriber(@PathVariable Long id, @ModelAttribute Subscriber subscriber) {
        subscriber.setId(id);
        subscriberRepository.save(subscriber);
        return "redirect:/subscribers/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteSubscriber(@PathVariable Long id) {
        subscriberRepository.deleteById(id);
        return "redirect:/subscribers/list";
    }
}
