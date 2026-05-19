package m3.module3.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Students {

    @Id
    private int studentId;

    @Column(nullable = false, unique = true, length = 20)
    private String studentCode;

    @Column(length = 100)
    private String major;

    @Column(length = 50)
    private String classname;

    private LocalDate dateOfBirth;

    private String address;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "mentor_id")
    private Mentors mentor;

    @OneToOne
    @JoinColumn(name = "user_id")
    private Users user;
}
