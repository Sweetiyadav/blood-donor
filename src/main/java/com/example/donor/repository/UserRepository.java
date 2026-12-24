package com.example.donor.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.donor.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByUserTypeAndBloodGroup_TypeAndCityAndState(User.UserType type, String bloodType, String city, String state);
}
