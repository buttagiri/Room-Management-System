package com.example.hostel.controller;

import com.example.hostel.entity.Room;
import com.example.hostel.service.sinterface.RoomServiceI;
import com.example.hostel.dto.RoomRequestDTO;
import com.example.hostel.dto.RoomResponseDTO;
import com.example.hostel.dto.RoomResponseDTOA;
import com.example.hostel.apiresponse.ApiResponse;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomServiceI roomServiceI;
    
    public RoomController(RoomServiceI roomServiceI) {
        this.roomServiceI = roomServiceI;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoomResponseDTO>> createRoom(@Valid @RequestBody RoomRequestDTO roomRequestDTO) {

        RoomResponseDTO response = roomServiceI.createRoom(roomRequestDTO);
        ApiResponse<RoomResponseDTO> apiResponse = new ApiResponse(true,"Room Created Successfully",response);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);

    }

    @GetMapping
    public ResponseEntity<Page<Room>> getAllRooms(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Room> rooms = roomServiceI.getAllRooms(pageable);

        return ResponseEntity.ok(rooms);
}  

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoomResponseDTOA>> getRoomById(@PathVariable Long id) {
        RoomResponseDTOA response = roomServiceI.getRoomById(id);

        if (response != null) {
            ApiResponse<RoomResponseDTOA> apiResponse = new ApiResponse(true,"Room Fetched Successfully",response);
            return ResponseEntity.ok(apiResponse);
        } else {
            ApiResponse<RoomResponseDTOA> apiResponse = new ApiResponse(false,"Room not found",response);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
        }
    }

    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom) {
        return roomServiceI.updateRoom(id, updatedRoom);
    }

    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Long id) {
        roomServiceI.deleteRoom(id);
        return "Room deleted successfully!";
    }
}