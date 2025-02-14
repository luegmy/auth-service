package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.util.AuthorityName;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorityRepository extends CrudRepository<AuthorityEntity, Long> {

    Optional<AuthorityEntity> findByName(AuthorityName name);

    //List<AuthorityEntity> findByNameIn(@Param("names") List<String> names);
    List<AuthorityEntity> findAuthorityEntitiesByNameIn(List<AuthorityName> authorityNames);
}


