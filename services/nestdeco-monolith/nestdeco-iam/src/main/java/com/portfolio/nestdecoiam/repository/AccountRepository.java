package com.portfolio.nestdecoiam.repository;

import com.portfolio.nestdecoiam.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, UUID> {
    boolean existsAccountEntitiesByEmail(String email);
}
