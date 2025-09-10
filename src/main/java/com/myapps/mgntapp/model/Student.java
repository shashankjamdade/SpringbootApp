package com.myapps.mgntapp.model;

import com.myapps.mgntapp.model.Department;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity
@Schema(description = "Student entity containing all student details and relationships.")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Schema(description = "Student ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(nullable = false, unique = true)
    @Schema(description = "Unique roll number", example = "103", required = true)
    private String rollNo;

    @Column(nullable = false)
    @Schema(description = "Student name", example = "Sagar L", required = true)
    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "department_id", referencedColumnName = "deptId")
    @Schema(description = "Department details", required = true)
    private Department department;

    @Embedded
    @Schema(description = "Address details", required = true)
    private Address address;

    @Schema(description = "Mobile number (10 digits or +91 followed by 10 digits)", example = "+919876543210", required = true)
    @ValidMobile
    private String mobile;
}
