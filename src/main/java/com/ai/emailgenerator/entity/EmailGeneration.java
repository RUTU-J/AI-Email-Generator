package com.ai.emailgenerator.entity;

import com.ai.emailgenerator.enums.EmailPurpose;
import com.ai.emailgenerator.enums.EmailTone;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class EmailGeneration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String receivedEmail; //email pasted by user
    @Enumerated(EnumType.STRING)
    private EmailTone tone;      //Formal, professional, friendly, etc.
    @Enumerated(EnumType.STRING)
    private EmailPurpose purpose; // Job reply, follow-up, thank you, etc.
    private String senderName; //Name of the person/company who sent the email
    private String username;   // Name used in the generated reply
    private String generatedReply; // AI-generated email response
    private LocalDateTime createdAt; // Date and time when it was generated
    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }

}
