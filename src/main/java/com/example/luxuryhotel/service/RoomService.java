package com.example.luxuryhotel.service;

import com.example.luxuryhotel.entity.Room;
import java.util.List;
import java.util.Optional;

public interface RoomService {

    List<Room> getAllRooms();

    List<Room> getAvailableRooms();

    Optional<Room> getRoomById(Long id);

    Room saveRoom(Room room);

    List<Room> getActiveRooms();
}

