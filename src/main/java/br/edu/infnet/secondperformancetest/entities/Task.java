package br.edu.infnet.secondperformancetest.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity @Table(name = "tasks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 140)
    private String title;

    @Column(length = 4000)
    private String description;

    @Column(nullable = false)
    private boolean done;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;

    @PrePersist
    void prePersist() { this.createdAt = OffsetDateTime.now(); }

    @PreUpdate
    void preUpdate() { this.updatedAt = OffsetDateTime.now(); }
}
