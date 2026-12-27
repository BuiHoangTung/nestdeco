package com.portfolio.nestdecouser.infrastructure.persistence.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
}
