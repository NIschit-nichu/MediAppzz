package com.example.doctorapp.service;

import com.example.doctorapp.entity.User;
import com.example.doctorapp.repository.UserRepository;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Called from user controller on dashboard view.
     * Creates a DB user record if not present.
     */
    public User getOrCreateFromOAuth2(OAuth2AuthenticationToken authToken) {
        Map<String, Object> attributes = authToken.getPrincipal().getAttributes();

        String oauthId = (String) attributes.get("sub"); // Google subject ID
        String name = (String) attributes.getOrDefault("name", "Unknown");
        String email = (String) attributes.get("email");

        return userRepository.findByOauthId(oauthId)
                .orElseGet(() -> {
                    User user = new User(oauthId, name, email);
                    return userRepository.save(user);
                });
    }

    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
}
