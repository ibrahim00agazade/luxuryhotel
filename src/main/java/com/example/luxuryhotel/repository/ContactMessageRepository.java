package com.example.luxuryhotel.repository;

import com.example.luxuryhotel.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    List<ContactMessage> findAllByOrderBySentAtDesc();

    long countByReadFalse();
}
