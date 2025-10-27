package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.RoleEntity;
import com.gage.security.util.RoleName;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface AuthorityRepository extends CrudRepository<RoleEntity,Long> {

    Optional<RoleEntity> findByName(RoleName name);
    Set<RoleEntity> findAuthorityEntitiesByNameIn(List<RoleName> authorityNames);
}
