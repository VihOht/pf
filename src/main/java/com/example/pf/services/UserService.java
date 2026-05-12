package com.example.pf.services;

import com.example.pf.exceptions.BadRequestException;
import com.example.pf.exceptions.NotFoundException;
import com.example.pf.models.RegisterUserDTO;
import com.example.pf.models.UpdateUserDTO;
import com.example.pf.models.User;
import com.example.pf.models.UserPapel;
import com.example.pf.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public User getUser(Long userId) {
        return  userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
    }

    public void registerUser(RegisterUserDTO request) {
        if (request.getNome().isEmpty() || request.getCpf().isEmpty()) {
            throw new BadRequestException("Name and Cpf is required");
        }
        if (userRepository.findByCpf(request.getCpf()).isPresent()) {
            throw new BadRequestException("Cpf already registered");
        }
        String formatedCpf = request.getCpf().replaceAll("\\D", "");
        if (formatedCpf.length() != 11) {
            throw new BadRequestException("Cpf must have 11 digits");
        }
        User user = new User();
        user.setCpf(formatedCpf);
        user.setNome(request.getNome());
        if (request.getPapel() != null) {
            user.setPapel(request.getPapel());
        }
        userRepository.save(user);
    }

    public User updateUser(UpdateUserDTO request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new NotFoundException("User not found"));
        if (!request.getNome().isEmpty()) {
            user.setNome(request.getNome());
        }
        if (!(request.getPapel() == null)) {
            user.setPapel(request.getPapel());
        }
        userRepository.save(user);
        return user;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public UserPapel getUserPapel(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found")).getPapel();
    }


}
