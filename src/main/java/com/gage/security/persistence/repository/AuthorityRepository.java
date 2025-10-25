package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.RoleEntity;
import com.gage.security.util.RoleName;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorityRepository extends CrudRepository<RoleEntity,Long> {

    Optional<RoleEntity> findByName(RoleName name);
}
