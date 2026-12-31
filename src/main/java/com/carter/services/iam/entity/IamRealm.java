package com.carter.services.iam.entity;

import com.carter.services.iam.entity.base.AuditedEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Owns an isolated realm and the authoritative authorization revision.
 *
 * @author Rahul-Binu
 */
@Entity
@Table(name = "iam_realm", schema = "iam")
@Getter
@Setter
@NoArgsConstructor
public class IamRealm extends AuditedEntity {
    @Column(name = "realm_key", nullable = false, length = 80)
    private String realmKey;

    @Column(name = "display_name", nullable = false, length = 160)
    private String displayName;

    @Column(name = "description", columnDefinition = "text")
    private String description;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "platform_realm", nullable = false)
    private boolean platformRealm;

    @Column(name = "authorization_version", nullable = false)
    private long authorizationVersion = 1L;

    @Column(name = "email_unique", nullable = false)
    private boolean emailUnique = true;

    @Column(name = "password_minimum_length", nullable = false)
    private int passwordMinimumLength = 12;

    @Column(name = "password_maximum_length", nullable = false)
    private int passwordMaximumLength = 128;

    @Column(name = "password_history_size", nullable = false)
    private int passwordHistorySize = 5;

    @Column(name = "maximum_failed_attempts", nullable = false)
    private int maximumFailedAttempts = 5;

    @Column(name = "lockout_seconds", nullable = false)
    private int lockoutSeconds = 900;

    @Column(name = "mfa_required", nullable = false)
    private boolean mfaRequired;

    @Column(name = "maximum_concurrent_sessions", nullable = false)
    private int maximumConcurrentSessions = 5;

    @Column(name = "access_token_seconds", nullable = false)
    private int accessTokenSeconds = 300;

    @Column(name = "refresh_token_seconds", nullable = false)
    private int refreshTokenSeconds = 28800;

    @Column(name = "maximum_grant_seconds", nullable = false)
    private int maximumGrantSeconds = 86400;

}
