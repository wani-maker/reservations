package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Reservation;
import com.example.demo.entity.ReservationStatus;
import com.example.demo.repository.ReservationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;

//  insert
    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

//   select
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }
    
// 　select ACTIVE only
    public List<Reservation> findActiveReservations() {
        return reservationRepository.findByStatusOrderByReserveDateTimeAsc(ReservationStatus.ACTIVE);
    }
}

