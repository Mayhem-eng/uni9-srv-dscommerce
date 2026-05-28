package br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper;

import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserUpdateRequestDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.application.domain.User;
import jakarta.validation.Valid;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserEntity toDomainFromEntity(User user);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    UserEntity CreateUserToDomainFromEntity(User user);

    User toEntityFromDomain(UserEntity savedUser);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role",  ignore = true)
    User toRequestFromDomain(@Valid UserRequestDto userRequestDto);


    @BeanMapping(nullValuePropertyMappingStrategy =  NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "id", target = "id")
    @Mapping(target = "role", ignore = true)
    User updateusertoRequestFromDomain(Long id, UserUpdateRequestDto userRequestDto, @MappingTarget User user);

    UserResponseDto toDomainFromResponseDto(User userCreated);

    @BeanMapping(nullValuePropertyMappingStrategy =  NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityUserFromDomain(User user, @MappingTarget UserEntity userEntity);

    List<User> toListEntityFromListDomain(List<UserEntity> usersEntities);

    List<UserResponseDto> toListDomainFromListResponseDto(List<User> users);

}
