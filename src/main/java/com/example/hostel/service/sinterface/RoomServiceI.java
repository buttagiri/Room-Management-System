package com.example.hostel.service.sinterface;

import com.example.hostel.entity.Room;
import com.example.hostel.dto.RoomRequestDTO;
import com.example.hostel.dto.RoomResponseDTO;
import com.example.hostel.dto.RoomResponseDTOA;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoomServiceI{

    RoomResponseDTO createRoom(RoomRequestDTO roomRequestDTO);
    Page<Room> getAllRooms(Pageable pageable);
    RoomResponseDTOA getRoomById(Long id);
    Room updateRoom(Long id, Room updatedRoom);
    void deleteRoom(Long id);
    Long countTotalRooms();

}