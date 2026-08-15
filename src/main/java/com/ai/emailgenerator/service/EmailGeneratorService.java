package com.ai.emailgenerator.service;

import com.ai.emailgenerator.dto.EmailRequest;
import com.ai.emailgenerator.dto.EmailResponse;
import com.ai.emailgenerator.entity.EmailGeneration;
import com.ai.emailgenerator.exception.EmailNotFoundException;
import com.ai.emailgenerator.repository.EmailGenerationRepository;
import com.ai.emailgenerator.util.PromptBuilder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailGeneratorService {

    private final EmailGenerationRepository emailGenerationRepository;
    private final AiService aiService;

    public EmailGeneratorService(
            EmailGenerationRepository emailGenerationRepository,
            AiService aiService) {

        this.emailGenerationRepository = emailGenerationRepository;
        this.aiService = aiService;
    }

    // Generate AI reply and save it in database
    public EmailResponse generateEmailReply(EmailRequest request) {

        // 1. Build prompt
        String prompt = PromptBuilder.buildEmailPrompt(request);

        // 2. Call Gemini AI
        String generatedReply = aiService.generateReply(prompt);

        // 3. Create entity
        EmailGeneration emailGeneration = new EmailGeneration();

        emailGeneration.setReceivedEmail(request.getReceivedEmail());
        emailGeneration.setTone(request.getTone());
        emailGeneration.setPurpose(request.getPurpose());
        emailGeneration.setSenderName(request.getSenderName());
        emailGeneration.setUsername(request.getUsername());
        emailGeneration.setGeneratedReply(generatedReply);

        // 4. Save to database
        EmailGeneration savedEmail =
                emailGenerationRepository.save(emailGeneration);

        // 5. Return DTO
        return convertToResponse(savedEmail);
    }

    // Get all email history
    public List<EmailResponse> getAllEmailHistory() {

        return emailGenerationRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get email by ID
    public EmailResponse getEmailById(Long id) {

        EmailGeneration emailGeneration =
                emailGenerationRepository.findById(id)
                        .orElseThrow(() ->
                                new EmailNotFoundException(id));

        return convertToResponse(emailGeneration);
    }

    // Delete email by ID
    public void deleteEmailById(Long id) {

        if (!emailGenerationRepository.existsById(id)) {
            throw new EmailNotFoundException(id);
        }

        emailGenerationRepository.deleteById(id);
    }

    // Convert Entity to Response DTO
    private EmailResponse convertToResponse(
            EmailGeneration emailGeneration) {

        return new EmailResponse(
                emailGeneration.getId(),
                emailGeneration.getReceivedEmail(),
                emailGeneration.getTone(),
                emailGeneration.getPurpose(),
                emailGeneration.getSenderName(),
                emailGeneration.getUsername(),
                emailGeneration.getGeneratedReply(),
                emailGeneration.getCreatedAt()
        );
    }
}