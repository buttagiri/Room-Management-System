package com.example.hostel.dto;

public class RoomResponseDTO{

    private Long id;
    private String roomNumber;

    public RoomResponseDTO() {}

    public RoomResponseDTO(Long id, String roomNumber){
        this.id = id;
        this.roomNumber = roomNumber;
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getRoomNumber(){
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber){
        this.roomNumber = roomNumber;
    }

}