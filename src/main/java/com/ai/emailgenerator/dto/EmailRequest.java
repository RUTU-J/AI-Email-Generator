package com.ai.emailgenerator.dto;

import com.ai.emailgenerator.enums.EmailPurpose;
import com.ai.emailgenerator.enums.EmailTone;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmailRequest {

    @NotBlank(message = "Received email cannot be empty")
    private String receivedEmail;

    @NotNull(message = "Tone is required")
    private EmailTone tone;

    @NotNull(message = "Purpose is required")
    private EmailPurpose purpose;

    private String senderName;

    @NotBlank(message = "User name cannot be empty")
    private String username;
}