package com.carter.services.iam.entity.base;


import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

/**
 * Requires explicit realm ownership for every tenant-owned record.
 *
 * @author Rahul-Binu
 */
@MappedSuperclass
@Getter
@Setter
public abstract class RealmEntity extends AuditedEntity {
    @Column(nullable = false, updatable = false)
    private UUID realmId;
}
