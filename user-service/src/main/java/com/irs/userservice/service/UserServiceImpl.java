package com.irs.userservice.service;

import com.irs.userservice.dto.UserRequest;
import com.irs.userservice.dto.UserResponse;
import com.irs.userservice.entity.User;
import com.irs.userservice.exception.DuplicateEmailException;
import com.irs.userservice.exception.UserNotFoundException;
import com.irs.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        String email = normalizeEmail(userRequest.email());
        if (userRepository.existsByEmail(email)){
            throw new DuplicateEmailException("Usuario con email " + email + " ya existe");
        }
        User user = new User();
        user.setName(userRequest.name().trim());
        user.setEmail(email);
        user.setPhone(userRequest.phone());

        User userSaved = this.userRepository.save(user);

        return mapToResponse(userSaved);
    }

    public List<UserResponse> getAllUsers() {
        return this.userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        User user = findById(id);
        return mapToResponse(user);
    }

    @Transactional
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        User user = findById(id);
        String email = normalizeEmail(userRequest.email());

        if (this.userRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateEmailException("Email " + email + " ya usado por otro usuario");
        }

        user.setName(userRequest.name().trim());
        user.setEmail(email);
        user.setPhone(userRequest.phone());
        User userUpdated = this.userRepository.save(user);

        return mapToResponse(userUpdated);
    }

    @Transactional
    public void deleteUser(Long id){
        User user = findById(id);
        this.userRepository.delete(user);
    }

    private User findById(Long id) {
        return this.userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("Usuario con id " + id + " no encontrado"));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
