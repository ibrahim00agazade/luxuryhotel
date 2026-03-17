package com.example.luxuryhotel.entity;

import com.example.luxuryhotel.enums.CampaignType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "campaigns")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private CampaignType type;

    private Double discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;

    @Column(name = "is_active")
    private Boolean active; // Boolean (böyüklə) yazıldı, Lombok getActive() yaradacaq
}