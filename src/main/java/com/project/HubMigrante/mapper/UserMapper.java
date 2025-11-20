package com.project.HubMigrante.mapper;

import org.mapstruct.*;

import com.project.HubMigrante.dto.request.UserRequestDTO;
import com.project.HubMigrante.dto.response.UserResponseDTO;
import com.project.HubMigrante.entity.User;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRequestDTO request);

    UserResponseDTO toResponse(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(UserRequestDTO request, @MappingTarget User user);

}
