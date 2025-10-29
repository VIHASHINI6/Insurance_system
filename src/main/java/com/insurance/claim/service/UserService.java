package com.insurance.claim.service;

import com.insurance.claim.entity.User;
import com.insurance.claim.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AuditService auditService;
    
    public UserService(UserRepository userRepository, AuditService auditService) {
        this.userRepository = userRepository;
        this.auditService = auditService;
    }
    
    public User register(User user) {
        User saved = userRepository.save(user);
        auditService.log("CREATE", "User", saved.getId(), user.getUsername());
        return saved;
    }
    
    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
}
