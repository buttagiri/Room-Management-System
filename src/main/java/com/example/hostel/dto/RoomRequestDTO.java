package com.example.hostel.dto;

public class  RoomRequestDTO{

    private String roomNumber;
    private String roomType;
    private int capacity;

    public RoomRequestDTO() {}

    public RoomRequestDTO(String roomNumber,String roomType,int capacity){
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
    }

    public String getRoomNumber(){
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber){
        this.roomNumber = roomNumber;
    }

    public String getRoomType(){
        return roomType;
    }

    public void setRoomType(String roomType){
        this.roomType = roomType;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
}
