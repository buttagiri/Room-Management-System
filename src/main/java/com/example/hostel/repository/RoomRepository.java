package com.example.hostel.repository;

import com.example.hostel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
    // Ready-made methods available automatically:
    // save(), findAll(), findById(), deleteById()
}
