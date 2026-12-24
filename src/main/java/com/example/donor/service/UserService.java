package com.example.donor.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.donor.entity.User;
import com.example.donor.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public List<User> findDonors(String bloodType, String city, String state) {
        return userRepository.findByUserTypeAndBloodGroup_TypeAndCityAndState(User.UserType.DONOR, bloodType, city, state);
    }
}