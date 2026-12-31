package com.carter.services.iam.service;

import com.carter.services.iam.dto.RealmRequestDTO;
import com.carter.services.iam.dto.RealmResponseDTO;


/**
 * Exposes realm lifecycle controls while separating platform and realm privileges.
 *
 * @author Rahul-Binu
 */
public interface RealmService {

	RealmResponseDTO create(RealmRequestDTO request);

}
