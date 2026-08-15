package com.ai.emailgenerator.controller;

import com.ai.emailgenerator.dto.EmailRequest;
import com.ai.emailgenerator.dto.EmailResponse;
import com.ai.emailgenerator.service.EmailGeneratorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {
    @Autowired
    private EmailGeneratorService  emailGeneratorService;

    // Generate an AI email reply and save it in database
    @PostMapping("/generate")
public ResponseEntity<EmailResponse>generateEmail( @Valid @RequestBody EmailRequest request){
   EmailResponse response = emailGeneratorService.generateEmailReply(request);
   return ResponseEntity.ok(response);

}

    // Get all generated email history
    @GetMapping("/history")
    public ResponseEntity<?> getAllEmailHistory() {

        return ResponseEntity.ok(emailGeneratorService.getAllEmailHistory());
    }

    // Get one generated email by id
    @GetMapping("/history/{id}")
    public ResponseEntity<EmailResponse> getEmailById(
            @PathVariable Long id) {

        return ResponseEntity.ok(emailGeneratorService.getEmailById(id));
    }

    // Delete one generated email history record
    @DeleteMapping("/history/{id}")
    public ResponseEntity<String> deleteEmail(
            @PathVariable Long id) {

        emailGeneratorService.deleteEmailById(id);

        return ResponseEntity.ok("Email history deleted successfully");
    }

}
