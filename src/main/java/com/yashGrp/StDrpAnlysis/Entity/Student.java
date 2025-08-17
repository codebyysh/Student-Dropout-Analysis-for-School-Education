package com.yashGrp.StDrpAnlysis.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Demographic
    @Min(value = 3, message = "Age must be >=3")
    @Max(value = 25, message = "Age must be <=25")
    @NotNull(message = "Age is required")
    private Integer age; // required[5]

    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male/Female/Other")
    private String gender; // optional[5]

    private String socialStatus; // e.g., EWS/General/Other[5]

    // Academic
    @NotNull(message = "Attendance rate required")
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double attendanceRate; // 0–100%[5]

    @NotNull(message = "Grade average required")
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "100.0", inclusive = true)
    private Double gradeAverage; // 0–100[5]

    // Behavior & Social
    @Min(0)
    private Integer behaviorIncidents; // count per term/year[5]

    @Min(0)
    private Integer extracurricularParticipation; // count of activities[5]

    // School Environment
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "10.0", inclusive = true)
    private Double schoolSupportScore; // 0–10 subjective index[5]

    // Parental
    private String parentalEducationLevel; // e.g., Primary/Secondary/Graduate[5]

    // Future fields for analytics
    // private Boolean dropoutFlag;
    // private Double riskScore;
}
