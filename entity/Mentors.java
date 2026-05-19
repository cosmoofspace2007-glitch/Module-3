package m3.module3.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "mentors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mentors {

    @Id
    private Integer mentorId;

    @Column(length = 100)
    private String department;

    @Column(length = 50)
    private String academicRank;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


    @MapsId
    @OneToOne
    @JoinColumn(name = "user_id")
    private Users user;
}
