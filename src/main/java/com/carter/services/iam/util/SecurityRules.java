package com.carter.services.iam.util;

import java.util.regex.Pattern;

/**
 * Centralizes stable normalization and exact-match input security rules.
 *
 * @author Rahul-Binu
 */

public final class SecurityRules {
	private static final Pattern REALM = Pattern.compile("[a-z0-9][a-z0-9-]{0,79}");
	

    /**
     * Validates an immutable issuer-path key without silently changing it.
     * @param value the exact requested key
     * @return the validated key
     */
    public static String realmKey(String value) {
        if (value == null || !REALM.matcher(value).matches()) {
            throw new IllegalArgumentException("Realm key must be lower-case letters, digits and hyphens");
        }
        return value;
    }
}
