package com.myapps.mgntapp.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Schema(description = "Department entity containing department details.")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Department ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long deptId;

    @Column(nullable = false, unique = true)
    @Schema(description = "Department name", example = "ECE", required = true)
    private String deptName;
}
