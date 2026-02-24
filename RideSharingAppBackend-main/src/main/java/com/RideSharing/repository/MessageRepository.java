package com.RideSharing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RideSharing.model.Message;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findBySenderAndReceiverOrReceiverAndSenderOrderByTimestampAsc(
            String s1, String r1,
            String s2, String r2);
}
