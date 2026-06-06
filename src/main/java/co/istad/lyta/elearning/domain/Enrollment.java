package co.istad.lyta.elearning.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (nullable = false)
    private Integer id;

    @Column (length = 6)
    private LocalDateTime enrolledAt;

    @Column (length = 6)
    private LocalDateTime paymentAt;

    private String paymentMethod;
    private Boolean paymentStatus;


    @ManyToOne
    private StudentProfile studentProfile;

    @ManyToOne
    private Course course;
}
