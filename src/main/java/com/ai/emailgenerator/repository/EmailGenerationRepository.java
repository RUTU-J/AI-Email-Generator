package com.ai.emailgenerator.repository;

import com.ai.emailgenerator.entity.EmailGeneration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailGenerationRepository extends
        JpaRepository<EmailGeneration ,Long> {
}
