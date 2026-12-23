package com.portfolio.nestdecouser.infrastructure.persistence.user;

import com.portfolio.nestdecouser.domain.model.user.User;
import com.portfolio.nestdecouser.domain.model.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
class UserRepositoryImpl implements UserRepository {
    private final UserJpaRepository userJpaRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public void save(User user) {
        UserEntity userEntity = this
                .userPersistenceMapper.toEntity(user);

        this.userJpaRepository.save(userEntity);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return this.userJpaRepository.findById(id)
                .map(this.userPersistenceMapper::toDomain);
    }
}
