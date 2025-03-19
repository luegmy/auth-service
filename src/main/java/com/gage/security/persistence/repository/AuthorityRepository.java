package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.util.RoleEnum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorityRepository extends CrudRepository<AuthorityEntity,Long> {

    Optional<AuthorityEntity> findByName(RoleEnum name);
    List<AuthorityEntity> findAuthorityEntitiesByNameIn(List<RoleEnum> authorityNames);
}
