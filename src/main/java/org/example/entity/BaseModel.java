package org.example.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@MappedSuperclass
public abstract class BaseModel {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;
@CreationTimestamp
private Instant createdAt;

    public int getUserId() {
        return userId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
