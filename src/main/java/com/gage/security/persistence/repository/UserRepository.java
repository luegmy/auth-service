package com.gage.security.persistence.repository;

import com.gage.security.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {

    @Query("""
        SELECT DISTINCT u
        FROM User u
        LEFT JOIN FETCH u.authorities r
        LEFT JOIN FETCH r.permissions
        WHERE u.username = :username
    """)
    Optional<UserEntity> findByUsernameWithAuthorities(
            @Param("username") String username
    );
}
