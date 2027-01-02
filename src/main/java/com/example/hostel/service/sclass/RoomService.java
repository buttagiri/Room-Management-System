package com.example.hostel.service.sclass;

import com.example.hostel.service.sinterface.RoomServiceI;
import com.example.hostel.entity.Room;
import com.example.hostel.dto.RoomRequestDTO;
import com.example.hostel.dto.RoomResponseDTO;
import com.example.hostel.dto.RoomResponseDTOA;
import com.example.hostel.repository.RoomRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@Service
public class RoomService implements RoomServiceI{

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public RoomResponseDTO createRoom(RoomRequestDTO roomRequestDTO) {

        Room room = new Room();
        
        room.setRoomNumber(roomRequestDTO.getRoomNumber());
        room.setRoomType(roomRequestDTO.getRoomType());
        room.setCapacity(roomRequestDTO.getCapacity());

        Room saveRoom = roomRepository.save(room);
        
        return new RoomResponseDTO(saveRoom.getId(),saveRoom.getRoomNumber());
    }

    @Override
    public Page<Room> getAllRooms(Pageable pageable) {
        
        return roomRepository.findAll(pageable);
    }

    @Override
    public RoomResponseDTOA getRoomById(Long id) {
        Optional<Room> room = roomRepository.findById(id);

        if(room.isEmpty()){
            return null;
        }

        Room roomDetails = room.get();

        return new RoomResponseDTOA(roomDetails.getRoomNumber());
    }

    @Override
    public Room updateRoom(Long id, Room updatedRoom) {
        Room existingRoom = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + id));

        existingRoom.setRoomNumber(updatedRoom.getRoomNumber());
        existingRoom.setRoomType(updatedRoom.getRoomType());
        existingRoom.setCapacity(updatedRoom.getCapacity());

        return roomRepository.save(existingRoom);
    }

    @Override
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    @Override
    public Long countTotalRooms() {
        return roomRepository.countTotalRooms();
    }
}