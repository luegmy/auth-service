package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.AuthorityEntity;
import com.gage.security.util.AuthorityName;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;


public interface AuthorityRepository extends CrudRepository<AuthorityEntity,Long> {
    Optional<AuthorityEntity> findByName(AuthorityName name);
}
