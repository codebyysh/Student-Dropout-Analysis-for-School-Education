package com.yashGrp.StDrpAnlysis.Entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "action_plans")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ActionPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    private String title;          // e.g., "Counseling Session"
    private String description;    // details
    private String owner;          // counselor/teacher name or id
    private LocalDate startDate;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private PlanStatus status;     // PLANNED, IN_PROGRESS, DONE, BLOCKED

    public enum PlanStatus {
        PLANNED, IN_PROGRESS, DONE, BLOCKED
    }

}
