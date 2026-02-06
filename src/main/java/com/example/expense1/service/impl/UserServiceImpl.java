package com.example.expense1.service.impl;

import com.example.expense1.model.dto.UserDTO;
import com.example.expense1.model.entity.User;
import com.example.expense1.repository.UserRepository;
import com.example.expense1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
@Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @Override
    public UserDTO create(UserDTO dto) {
        User user = User.builder()
                .title(dto.getTitle())
                .category(dto.getCategory())
                .amount(dto.getAmount())
                .expenseDate(dto.getExpenseDate())
                .build();

        user = userRepository.save(user);
        return mapToDTO(user);
    }
    @Override
    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }



    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public UserDTO update(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setTitle(dto.getTitle());
        user.setCategory(dto.getCategory());
        user.setAmount(dto.getAmount());
        user.setExpenseDate(dto.getExpenseDate());

        User updatedUser = userRepository.save(user);
        return mapToDTO(updatedUser);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .title(user.getTitle())
                .category(user.getCategory())
                .amount(user.getAmount())
                .expenseDate(user.getExpenseDate())
                .build();
    }
}















