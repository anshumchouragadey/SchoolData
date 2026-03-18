package com.anshum.schooldashboard.school_dashboard.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long Id;

    private String name;

    private String email;

    private String password;

    private String role;

    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;

}
