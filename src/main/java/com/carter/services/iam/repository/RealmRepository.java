package com.carter.services.iam.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.carter.services.iam.entity.IamRealm;

/**
 * Provides Spring Data JPA persistence for iam_realm; exposed service lookups must remain realm-qualified.
 *
 * @author Rahul-Binu
 */
@Repository
public interface RealmRepository extends JpaRepository<IamRealm, UUID>{

}
