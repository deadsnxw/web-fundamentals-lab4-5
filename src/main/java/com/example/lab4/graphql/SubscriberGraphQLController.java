package com.example.lab4.graphql;

import com.example.lab4.model.Subscriber;
import com.example.lab4.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class SubscriberGraphQLController {

    @Autowired
    private SubscriberRepository subscriberRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Subscriber> allSubscribers() {
        return subscriberRepository.findAll();
    }

    @QueryMapping
    public Subscriber subscriberById(@Argument Long id) {
        return subscriberRepository.findById(id).orElse(null);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Subscriber createSubscriber(
            @Argument String username,
            @Argument String email,
            @Argument String name,
            @Argument String password
    ) {
        Subscriber s = new Subscriber();
        s.setUsername(username);
        s.setEmail(email);
        s.setName(name);
        s.setPassword(password == null ? "" : password);
        return subscriberRepository.save(s);
    }

    @MutationMapping
    public Subscriber updateSubscriber(
            @Argument Long id,
            @Argument String username,
            @Argument String email,
            @Argument String name
    ) {
        return subscriberRepository.findById(id).map(s -> {
            if (username != null) s.setUsername(username);
            if (email != null) s.setEmail(email);
            if (name != null) s.setName(name);
            return subscriberRepository.save(s);
        }).orElse(null);
    }

    @MutationMapping
    public Boolean deleteSubscriber(@Argument Long id) {
        if (!subscriberRepository.existsById(id)) return false;
        subscriberRepository.deleteById(id);
        return true;
    }
}
