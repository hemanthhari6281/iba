package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.security.SecurityQuestionRequest;
import in.cts.genc.iba.entity.SecurityQuestion;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.exception.ValidationException;
import in.cts.genc.iba.repository.SecurityQuestionRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SecurityQuestionService {

    private final SecurityQuestionRepository securityQuestionRepository;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public List<SecurityQuestion> getUserSecurityQuestions() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return securityQuestionRepository.findByUserAndIsActiveTrueOrderByQuestionOrder(user);
    }

    public SecurityQuestion addSecurityQuestion(SecurityQuestionRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // Check if user already has maximum number of security questions (e.g., 3)
        long existingCount = securityQuestionRepository.countByUserAndIsActiveTrue(user);
        if (existingCount >= 3) {
            throw new ValidationException("Maximum number of security questions (3) already reached");
        }

        SecurityQuestion securityQuestion = SecurityQuestion.builder()
                .user(user)
                .question(request.getQuestion())
                .answerHash(passwordEncoder.encode(request.getAnswer().toLowerCase().trim()))
                .questionOrder(request.getQuestionOrder())
                .isActive(true)
                .build();

        return securityQuestionRepository.save(securityQuestion);
    }

    public SecurityQuestion updateSecurityQuestion(String questionId, SecurityQuestionRequest request) {
        SecurityQuestion securityQuestion = securityQuestionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Security question not found"));

        // Verify ownership
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!securityQuestion.getUser().getUsername().equals(username)) {
            throw new ValidationException("You can only update your own security questions");
        }

        securityQuestion.setQuestion(request.getQuestion());
        securityQuestion.setAnswerHash(passwordEncoder.encode(request.getAnswer().toLowerCase().trim()));
        securityQuestion.setQuestionOrder(request.getQuestionOrder());
        securityQuestion.setUpdatedAt(LocalDateTime.now());

        return securityQuestionRepository.save(securityQuestion);
    }

    public void deleteSecurityQuestion(String questionId) {
        SecurityQuestion securityQuestion = securityQuestionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Security question not found"));

        // Verify ownership
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!securityQuestion.getUser().getUsername().equals(username)) {
            throw new ValidationException("You can only delete your own security questions");
        }

        securityQuestion.setIsActive(false);
        securityQuestionRepository.save(securityQuestion);
    }

    public boolean verifySecurityAnswers(String userId, List<String> answers) {
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<SecurityQuestion> questions = securityQuestionRepository.findByUserAndIsActiveTrueOrderByQuestionOrder(user);
        
        if (questions.size() != answers.size()) {
            return false;
        }

        for (int i = 0; i < questions.size(); i++) {
            String providedAnswer = answers.get(i).toLowerCase().trim();
            if (!passwordEncoder.matches(providedAnswer, questions.get(i).getAnswerHash())) {
                return false;
            }
        }

        return true;
    }
}
