package com.example.hostel.dto;

public class StudentRequestDTO {

    private String name;
    private String email;
    private String number;
    private String address;
    private Long roomId;

    public StudentRequestDTO() {}

    public StudentRequestDTO(String name, String email, String number, String address, Long roomId) {
        this.name = name;
        this.email = email;
        this.number = number;
        this.address = address;
        this.roomId = roomId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
}
