package com.gage.security.persistence.repository;

import com.gage.security.persistence.entity.OAuthClientEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OAuthClientRepository extends CrudRepository<OAuthClientEntity,String> {
}
