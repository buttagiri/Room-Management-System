package com.example.hostel.repository;

import com.example.hostel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RoomRepository extends JpaRepository<Room, Long> {
    // Ready-made methods available automatically:
    // save(), findAll(), findById(), deleteById()

    @Query(value = "SELECT COUNT(*) FROM rooms", nativeQuery = true)
    Long countTotalRooms();
}
