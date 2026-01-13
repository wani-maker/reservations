package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    
    
//    キャンセル
    @Transactional
    public Reservation cancel(Integer id, String reason) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("予約が見つかりません"));

        if (r.getStatus() == ReservationStatus.CANCELED) {
            throw new IllegalStateException("すでにキャンセル済みです");
        }

        // 例：過去の予約はキャンセル不可にしたいなら
        if (r.getReserveDateTime() != null && r.getReserveDateTime().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("過去の予約はキャンセルできません");
        }
        
        System.out.println("=== cancel called: id=" + id + ", reason=" + reason);

        r.setStatus(ReservationStatus.CANCELED);
        r.setCanceledAt(LocalDateTime.now());
        r.setCancelReason(reason);

//        return r; // Transactional内なのでsave不要でもOK（好みでsaveしてもOK）
        return reservationRepository.save(r);
    }
    
}

