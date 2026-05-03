package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

    Boolean existsByEmail(String email);

}
