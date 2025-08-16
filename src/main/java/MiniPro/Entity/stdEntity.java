package MiniPro.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "citizen_plan_info")
public class stdEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CITIZEN_ID")
    private Integer citizenId;

    @Column(name = "NAME", length = 100)
    private String name;

    @Column(name = "EMAIL", length = 100)
    private String email;

    @Column(name = "PHNO")
    private Integer phno;

    @Column(name = "GENDER", length = 10)
    private String gender;

    @Column(name = "SSN")
    private Integer ssn;

    @Column(name = "PLAN_NAME", length = 50)
    private String planName;

    @Column(name = "PLAN_STATUS", length = 20)
    private String planStatus;

    @Column(name = "PLAN_START_DATE")
    private LocalDate planStartDate;

    @Column(name = "PLAN_END_DATE")
    private LocalDate planEndDate;

    @Column(name = "CREATE_DATE")
    private LocalDate createDate;

    @Column(name = "UPDATE_DATE")
    private LocalDate updateDate;

    // ===== Default constructor (Required by JPA) =====
    public stdEntity() {
    }

    // ===== Parameterized constructor =====
    public stdEntity(String name, String email, Integer phno, String gender, Integer ssn, String planName,
                     String planStatus, LocalDate planStartDate, LocalDate planEndDate,
                     LocalDate createDate, LocalDate updateDate) {
        this.name = name;
        this.email = email;
        this.phno = phno;
        this.gender = gender;
        this.ssn = ssn;
        this.planName = planName;
        this.planStatus = planStatus;
        this.planStartDate = planStartDate;
        this.planEndDate = planEndDate;
        this.createDate = createDate;
        this.updateDate = updateDate;
    }

    // ===== Getters and Setters =====
    // (Keep your existing getters/setters here)
}
