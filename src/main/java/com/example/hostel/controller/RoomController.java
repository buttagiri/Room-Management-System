package com.example.hostel.controller;

import com.example.hostel.entity.Room;
import com.example.hostel.entity.Student;
import com.example.hostel.service.sinterface.RoomServiceI;
import com.example.hostel.service.sinterface.StudentServiceI;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.PageRequest;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomServiceI roomServiceI;
    private final StudentServiceI studentServiceI;
    
    public RoomController(RoomServiceI roomServiceI, StudentServiceI studentServiceI) {
        this.roomServiceI = roomServiceI;
        this.studentServiceI = studentServiceI;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<RoomResponseDTO>> createRoom(@Valid @RequestBody RoomRequestDTO roomRequestDTO) {

        RoomResponseDTO response = roomServiceI.createRoom(roomRequestDTO);
        ApiResponse<RoomResponseDTO> apiResponse = new ApiResponse(true,"Room Created Successfully",response);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);

    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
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

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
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

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{roomId}/students")
        public ResponseEntity<ApiResponse<List<Student>>> getStudentsByRoomId(@PathVariable Long roomId) {
        List<Student> students = studentServiceI.getStudentsByRoomId(roomId);
        ApiResponse<List<Student>> apiResponse = new ApiResponse<>(true, "Students Fetched Successfully", students);
        return ResponseEntity.ok(apiResponse);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom) {
        return roomServiceI.updateRoom(id, updatedRoom);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Long id) {
        roomServiceI.deleteRoom(id);
        return "Room deleted successfully!";
    }

    @GetMapping("/{roomId}/students/count")
    public ResponseEntity<ApiResponse<Long>> countStudentsByRoomId(@PathVariable Long roomId){
        Long count = studentServiceI.countStudentsByRoomId(roomId);
        ApiResponse<Long> apiResponse = new ApiResponse<>(true, "Student count fetched successfully", count);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> countTotalRooms() {
        Long count = roomServiceI.countTotalRooms();
        ApiResponse<Long> apiResponse = new ApiResponse<>(true, "Total room count fetched successfully", count);
        return ResponseEntity.ok(apiResponse);
    }
}