package com.example.lab4.graphql;

import com.example.lab4.model.Mailing;
import com.example.lab4.model.Subscriber;
import com.example.lab4.repository.MailingRepository;
import com.example.lab4.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
public class MailingGraphQLController {

    @Autowired
    private MailingRepository mailingRepository;

    @Autowired
    private SubscriberRepository subscriberRepository;

    // ---------- Queries ----------

    @QueryMapping
    public List<Mailing> allMailings() {
        return mailingRepository.findAll();
    }

    @QueryMapping
    public Mailing mailingById(@Argument Long id) {
        return mailingRepository.findById(id).orElse(null);
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Mailing createMailing(
            @Argument String subject,
            @Argument String content,
            @Argument String sendDate,
            @Argument List<Long> subscriberIds
    ) {
        Mailing m = new Mailing();
        m.setSubject(subject);
        m.setContent(content);
        if (sendDate != null) m.setSendDate(LocalDate.parse(sendDate));
        if (subscriberIds != null && !subscriberIds.isEmpty()) {
            Set<Subscriber> subs = new HashSet<>(subscriberRepository.findAllById(subscriberIds));
            for (Subscriber s : subs) s.getMailings().add(m);
            m.setSubscribers(subs);
        }
        return mailingRepository.save(m);
    }

    @MutationMapping
    public Mailing updateMailing(
            @Argument Long id,
            @Argument String subject,
            @Argument String content,
            @Argument String sendDate,
            @Argument List<Long> subscriberIds
    ) {
        return mailingRepository.findById(id).map(m -> {
            if (subject != null) m.setSubject(subject);
            if (content != null) m.setContent(content);
            if (sendDate != null) m.setSendDate(LocalDate.parse(sendDate));
            if (subscriberIds != null) {
                Set<Subscriber> subs = new HashSet<>(subscriberRepository.findAllById(subscriberIds));
                for (Subscriber s : subs) s.getMailings().add(m);
                m.setSubscribers(subs);
            }
            return mailingRepository.save(m);
        }).orElse(null);
    }

    @MutationMapping
    public Boolean deleteMailing(@Argument Long id) {
        if (!mailingRepository.existsById(id)) return false;
        mailingRepository.deleteById(id);
        return true;
    }
}
