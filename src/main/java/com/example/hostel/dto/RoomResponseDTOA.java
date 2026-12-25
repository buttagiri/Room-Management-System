package com.example.hostel.dto;

public class RoomResponseDTOA{
    private String roomNumber;

    public RoomResponseDTOA() {}

    public RoomResponseDTOA(String roomNumber){
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber(){
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber){
        this.roomNumber = roomNumber;
    }
}