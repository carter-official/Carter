package com.carter.services.iam.dto;

import java.time.Instant;
import java.util.UUID;

import lombok.Data;

@Data
public class RealmResponseDTO {
	 private UUID id;
    private String realmKey;
    private String displayName;
    private String description;
    private boolean enabled;
    private boolean platformRealm;
    private long authorizationVersion;
    private boolean emailUnique;
    private boolean mfaRequired;
    private int passwordMinimumLength;
    private int passwordMaximumLength;
    private int passwordHistorySize;
    private int maximumFailedAttempts;
    private int lockoutSeconds;
    private int maximumConcurrentSessions;
    private int accessTokenSeconds;
    private int refreshTokenSeconds;
    private int maximumGrantSeconds;
    private Instant createdAt;
    private Instant updatedAt;
    private Long version;
}
