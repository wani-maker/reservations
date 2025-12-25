package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//JPAに「DB用のクラスです」と伝える
@Entity
//対応するテーブル名を指定
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
//@Getter + @Setter + @ToString + @EqualsAndHashCodeを自動生成
//@Data
public class Reservation {

//	主キー（Primary Key）指定
    @Id
//  自動採番（AUTO_INCREMENT）設定
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
//  必須入力
    @Column(nullable = false)
    @NotBlank(message = "名前は必須です")
    private String name;
    @Column(nullable = false)
    @NotBlank(message = "電話番号は必須です")
    private String tel;
    @Column(nullable = false)
	@NotNull(message = "日時を選択してください")
	@FutureOrPresent(message = "未来の日付を選択してください")
	private LocalDateTime reserveDateTime;
	
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
//  インスタンス生成時にACTIVEにする
    private ReservationStatus status = ReservationStatus.ACTIVE;

    private LocalDateTime canceledAt;

    @Column(length = 255)
    private String cancelReason;
	
//    @NotNull(message = "日付を選択してください")
//    @FutureOrPresent(message = "本日以降の日付を選択してください")
//    private LocalDate reserveDate;
//    @NotNull(message = "時間を選択してください")
//    private LocalTime reserveTime;

    // getter / setter
}
