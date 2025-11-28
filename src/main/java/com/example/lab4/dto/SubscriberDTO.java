package com.example.lab4.dto;

import lombok.Data;
import java.util.List;

@Data
public class SubscriberDTO {
    private Long id;
    private String username;
    private String email;
    private String name;
    private List<String> mailings;
}
