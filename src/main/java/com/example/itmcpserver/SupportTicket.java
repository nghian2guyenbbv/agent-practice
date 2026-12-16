package com.example.itmcpserver;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "support_tickets")
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private String email;

    @ElementCollection
    @CollectionTable(name = "support_ticket_comments", joinColumns = @JoinColumn(name = "ticket_id"))
    @Column(name = "comment", nullable = false, length = 2000)
    private List<String> comments = new ArrayList<>();

    protected SupportTicket() {
    }

    public SupportTicket(String description, String email) {
        this.description = description;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getComments() {
        return List.copyOf(comments);
    }

    public void addComment(String comment) {
        comments.add(comment);
    }
}
