package com.example.lab4.dto;

import lombok.Data;
import java.util.List;

@Data
public class MailingDTO {
    private Long id;
    private String subject;
    private String content;
    private String sendDate;
    private List<String> subscribers;
}
