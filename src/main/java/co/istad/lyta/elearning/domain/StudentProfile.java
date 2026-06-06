package co.istad.lyta.elearning.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name = "student_profiles")
public class StudentProfile {

    @Id
    @Column (nullable = false)
    private String userId;

    private String biography;
    private String facebookLink;
    private String githubLink;
    private String major;
    private String university;
    private String phoneNumber;


}
