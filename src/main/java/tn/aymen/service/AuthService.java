package tn.aymen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.aymen.dto.LoginRequest;
import tn.aymen.dto.RegisterRequest;
import tn.aymen.dto.TokenPair;
import tn.aymen.model.User;
import tn.aymen.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public void registerUser(RegisterRequest registerRequest){
         // Check if the username is already exists
        if(userRepository.existsByusername(registerRequest.getUsername())){
            throw new IllegalArgumentException("Username is already in use");
        }
        // save the user
        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole())
                .build();
        userRepository.save(user);
    }

    public TokenPair login(LoginRequest loginRequest){
        // authenticate the user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        // Set authentication in security context
        SecurityContextHolder.getContext().setAuthentication(authentication);
        // Generate token pair
        return jwtService.generateTokenPair(authentication);
    }






}
