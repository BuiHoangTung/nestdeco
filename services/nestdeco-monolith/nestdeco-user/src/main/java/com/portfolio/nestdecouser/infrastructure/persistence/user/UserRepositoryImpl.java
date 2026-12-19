package com.portfolio.nestdecouser.infrastructure.persistence.user;

import com.portfolio.nestdecouser.domain.model.user.User;
import com.portfolio.nestdecouser.domain.model.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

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
}
