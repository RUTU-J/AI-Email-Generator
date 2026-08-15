package com.ai.emailgenerator.dto;

import com.ai.emailgenerator.enums.EmailPurpose;
import com.ai.emailgenerator.enums.EmailTone;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailResponse {
    private Long id;
    private String receivedEmail;
    private EmailTone tone;
    private EmailPurpose purpose;
    private String senderName;
    private String username;
    private String generatedReply;
    private LocalDateTime createdAt;
}
