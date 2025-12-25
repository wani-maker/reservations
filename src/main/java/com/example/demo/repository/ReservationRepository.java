package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Reservation;
import com.example.demo.entity.ReservationStatus;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
	
    // status = ? で絞り、reserveDateTime を昇順で取得
    List<Reservation> findByStatusOrderByReserveDateTimeAsc(ReservationStatus status);
}

