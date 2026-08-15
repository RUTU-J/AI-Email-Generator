package com.ai.emailgenerator.util;

import com.ai.emailgenerator.dto.EmailRequest;

public class PromptBuilder {

    private PromptBuilder() {
    }

    public static String buildEmailPrompt(EmailRequest request) {

        String senderName = request.getSenderName() == null ||
                request.getSenderName().isBlank()
                ? "Sir/Madam"
                : request.getSenderName();

        return """
                You are a professional email-writing assistant.

                Write a complete email reply using the details below.

                Received Email:
                %s

                Tone: %s
                Purpose: %s
                Sender Name: %s
                User Name: %s

                Rules:
                - Return only the final email.
                - Add a suitable subject line.
                - Use simple professional English.
                - Keep it polite and concise.
                - Do not invent skills, dates, documents, experience, or other facts.
                - End the email with the user name.
                """
                .formatted(
                        request.getReceivedEmail(),
                        request.getTone(),
                        request.getPurpose(),
                        senderName,
                        request.getUsername()
                );
    }
}