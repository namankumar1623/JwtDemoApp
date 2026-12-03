package com.web.JWT_Project.Repository;

import com.web.JWT_Project.Model.UserAuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuthEntity,Long> {
    Optional<UserAuthEntity> findByUsername(String username);
}
