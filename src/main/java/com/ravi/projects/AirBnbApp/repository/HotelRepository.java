package com.ravi.projects.AirBnbApp.repository;

import com.ravi.projects.AirBnbApp.entity.Hotel;
import com.ravi.projects.AirBnbApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByOwner(User user);
}
