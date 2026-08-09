package com.Ecommerce.I.O_Store.Repository;

import com.Ecommerce.I.O_Store.Entity.UserEntity;
import com.Ecommerce.I.O_Store.Enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByMobile(String mobile);

    List<UserEntity> findByRole(Role role);
}