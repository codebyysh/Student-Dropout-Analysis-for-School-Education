package com.yashGrp.StDrpAnlysis.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "risk_assessments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RiskAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @NotNull
    @DecimalMin("0.0") @DecimalMax("1.0")
    private Double riskScore; // 0.0–1.0

    @NotBlank
    private String riskLevel; // LOW/MEDIUM/HIGH

    private String factors; // json or csv describing top contributing factors

    @NotNull
    private Instant assessedAt;
}

