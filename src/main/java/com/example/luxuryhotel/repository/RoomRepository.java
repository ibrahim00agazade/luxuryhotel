package com.example.luxuryhotel.repository;

import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.enums.RoomStatus;
import com.example.luxuryhotel.enums.RoomType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByStatus(RoomStatus status);

    List<Room> findByType(RoomType type);

    Optional<Room> findByRoomNumber(String roomNumber);
}

