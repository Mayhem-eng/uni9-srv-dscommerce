package br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper;

import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserResponseDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.application.domain.User;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserEntity toDomainFromEntity(User user);

    User toEntityFromDomain(UserEntity savedUser);

    @Mapping(target = "id", ignore = true)
    User toRequestFromDomain(@Valid UserRequestDto userRequestDto);

    UserResponseDto toDomainFromResponseDto(User userCreated);
}
