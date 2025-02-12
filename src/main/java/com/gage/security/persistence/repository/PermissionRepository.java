package com.gage.security.persistence.repository;


import com.gage.security.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface PermissionRepository extends CrudRepository<PermissionEntity, Long> {

    List<PermissionEntity> findByNameIn(@Param("names") Collection<String> names);

    Optional<PermissionEntity> findByName(String name);
}


















