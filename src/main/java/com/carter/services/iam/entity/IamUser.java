package com.carter.services.iam.entity;

import com.carter.services.iam.entity.base.RealmEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Stores normalized user identity without exposing credentials.
 *
 * @author Rahul-Binu
 */

@Entity
@Table(name = "iam_user", schema = "iam")
@Getter
@Setter
@NoArgsConstructor
public class IamUser extends RealmEntity{
    @Column(name = "username", nullable = false, length = 160)
    private String username;

    @Column(name = "first_name", length = 160)
    private String firstName;

    @Column(name = "last_name", length = 160)
    private String lastName;

    @Column(name = "email", length = 320)
    private String email;

    @Column(name = "email_key", length = 320)
    private String emailKey;

    @Column(name = "phone_number", length = 40)
    private String phoneNumber;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "email_verified", nullable = false)
    private boolean emailVerified;

    @Column(name = "account_locked", nullable = false)
    private boolean accountLocked;

    @Column(name = "locked_until")
    private Instant lockedUntil;

    @Column(name = "failed_login_attempts", nullable = false)
    private int failedLoginAttempts;

    @Column(name = "password_change_required", nullable = false)
    private boolean passwordChangeRequired = true;

    @Column(name = "last_login_at")
    private Instant lastLoginAt;

    @Column(name = "deactivated_at")
    private Instant deactivatedAt;

    @Column(name = "platform_administrator", nullable = false)
    private boolean platformAdministrator;
}
