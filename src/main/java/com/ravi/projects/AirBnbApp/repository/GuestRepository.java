package com.ravi.projects.AirBnbApp.repository;

import com.ravi.projects.AirBnbApp.entity.Guest;
import com.ravi.projects.AirBnbApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByUser(User user);
}