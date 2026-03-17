package com.example.luxuryhotel.service.impl;

import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.enums.RoomStatus;
import com.example.luxuryhotel.repository.RoomRepository;
import com.example.luxuryhotel.service.RoomService;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public List<Room> getAvailableRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE);
    }

    @Override
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    @Override
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public List<Room> getActiveRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE);
    }
}