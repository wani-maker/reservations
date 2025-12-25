package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Reservation;
import com.example.demo.service.ReservationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    // 予約フォーム表示
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        return "reservations/form";
    }

    // 予約登録処理
    @PostMapping
    public String create(@Valid @ModelAttribute Reservation reservation, BindingResult result, Model model) {

//      バリデーションエラーがある場合
        if (result.hasErrors()) {
            return "reservations/form"; // 入力画面に戻す
        }
        
//    	予約をDBへ保存
        Reservation saved = reservationService.save(reservation);
//      DBに保存した情報をModelにセット。（画面に表示させるため。）
        model.addAttribute("reservation", saved);
        return "reservations/complete"; // 完了画面
    }

    // 管理者向け一覧
    @GetMapping
    public String list(Model model) {
//    	DBの全てのデータを取得
//      model.addAttribute("reservations", reservationService.findAll());
    	model.addAttribute("reservations", reservationService.findActiveReservations());
        return "reservations/list"; // 一覧画面
    }
}
