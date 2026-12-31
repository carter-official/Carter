package com.carter.services.iam.mapper;

import com.carter.services.iam.dto.RealmResponseDTO;
import com.carter.services.iam.entity.IamRealm;
//import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.MappingTarget;
//import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;


/**
 * Separates mutable realm configuration from immutable issuer and platform fields.
 *
 * @author Rahul-Binu
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RealmMapper {
    /** Applies only explicitly approved, present configuration fields. */
//    @BeanMapping(ignoreByDefault = true, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//    @Mapping(target = "displayName", source = "displayName")
//    @Mapping(target = "description", source = "description")
//    @Mapping(target = "emailUnique", source = "emailUnique")
//    @Mapping(target = "mfaRequired", source = "mfaRequired")
//    @Mapping(target = "passwordMinimumLength", source = "passwordMinimumLength")
//    @Mapping(target = "passwordMaximumLength", source = "passwordMaximumLength")
//    @Mapping(target = "passwordHistorySize", source = "passwordHistorySize")
//    @Mapping(target = "maximumFailedAttempts", source = "maximumFailedAttempts")
//    @Mapping(target = "lockoutSeconds", source = "lockoutSeconds")
//    @Mapping(target = "maximumConcurrentSessions", source = "maximumConcurrentSessions")
//    @Mapping(target = "accessTokenSeconds", source = "accessTokenSeconds")
//    @Mapping(target = "refreshTokenSeconds", source = "refreshTokenSeconds")
//    @Mapping(target = "maximumGrantSeconds", source = "maximumGrantSeconds")
//    void patch(RealmPatchRequestDTO source, @MappingTarget IamRealm target);
	
    /** 
     * Returns the safe configuration view and optimistic concurrency version. 
     */
    RealmResponseDTO toResponse(IamRealm source);
}
