package com.yashGrp.StDrpAnlysis.Entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "alerts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @Enumerated(EnumType.STRING)
    private AlertType type; // RISK_HIGH, ATTENDANCE_DROP, BEHAVIOR_SPIKE, CUSTOM

    private String message;

    private boolean resolved;

    private Instant createdAt;
    private Instant resolvedAt;

    public enum AlertType {
        RISK_HIGH, ATTENDANCE_DROP, BEHAVIOR_SPIKE, CUSTOM
    }

}
