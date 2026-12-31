package com.carter.services.iam.service.impl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.carter.services.iam.common.exception.IamException;
import com.carter.services.iam.controller.RealmController;
import com.carter.services.iam.dto.RealmRequestDTO;
import com.carter.services.iam.dto.RealmResponseDTO;
import com.carter.services.iam.entity.IamRealm;
import com.carter.services.iam.mapper.RealmMapper;
import com.carter.services.iam.repository.RealmRepository;
import com.carter.services.iam.service.RealmService;
import com.carter.services.iam.util.SecurityRules;

import org.springframework.transaction.annotation.Transactional;   

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implements realm lifecycle controls with explicit platform separation and database-backed uniqueness changes.
 *
 * @author Rahul-Binu
 */

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class RealmServiceImpl implements RealmService {

    private final RealmMapper mapper;
    private final RealmRepository realms;
    
	@Override
	@Transactional
	public RealmResponseDTO create(RealmRequestDTO request) {
        log.info("Creating realm with key: {}", request.getRealmKey());

        try {
            IamRealm realm = new IamRealm();
            realm.setRealmKey(SecurityRules.realmKey(request.getRealmKey()));
            realm.setDisplayName(request.getDisplayName());
            realm.setDescription(request.getDescription());

            realms.saveAndFlush(realm);

            log.info("Realm created successfully with id: {}", realm.getId());
            return mapper.toResponse(realm);

        } catch (DataIntegrityViolationException e) {
            log.warn("Duplicate realm key rejected: {}", request.getRealmKey());
            throw IamException.conflict();
        }
    }

}
