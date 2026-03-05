package com.victor.test.repository;

import com.victor.test.model.PaymentStatus;
import com.victor.test.model.entity.Payment;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<@NonNull Payment, @NonNull UUID> {
    @Modifying
    @Query("""
        update Payment p
        set p.status = :status,
        p.lastModifiedDate = :lastModifiedDate
        where p.id = :id
    """)
    void updateStatus(UUID id, PaymentStatus status, Date lastModifiedDate);
}
