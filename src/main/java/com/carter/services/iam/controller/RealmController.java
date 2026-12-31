package com.carter.services.iam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carter.services.iam.dto.RealmRequestDTO;
import com.carter.services.iam.dto.RealmResponseDTO;
import com.carter.services.iam.service.RealmService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static com.carter.services.iam.common.constants.ApiConstants.REALMS;;
/**
 * Exposes realms through validated REST contracts and protected service boundaries.
 *
 * @author Rahul-Binu
 */

@RestController
@RequestMapping(REALMS)
@RequiredArgsConstructor
@Tag(name = "Realms")
@Slf4j
public class RealmController {

	private final RealmService service;
	
	
	/** Creates a realm under a protected platform operation. */
    @PostMapping
    public ResponseEntity<RealmResponseDTO> create(@Valid @RequestBody RealmRequestDTO request) { 
    	return ResponseEntity.status(201).body(service.create(request)); 
    	}
    
    
    
}
