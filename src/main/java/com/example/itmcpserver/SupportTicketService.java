package com.example.itmcpserver;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupportTicketService {

    private final SupportTicketRepository repository;

    public SupportTicketService(SupportTicketRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public SupportTicket createSupportTicket(String description, String email) {
        return repository.save(new SupportTicket(description, email));
    }

    @Transactional
    public String addComment(Long id, String comment) {
        SupportTicket ticket = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Support ticket " + id + " was not found."));
        ticket.addComment(comment);
        return "Comment added to support ticket " + id + ".";
    }
}
