package com.portfolio.nestdecouser.application.user.command.handler;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.nestdecouser.domain.model.user.*;
import com.portfolio.shared.core.dddabstraction.application.UseCase;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@UseCase
@AllArgsConstructor
@Slf4j
class CreateUserCommandHandler {
    private final UserRepository userRepository;

    @CommandHandler
    @Transactional
    public void handle(CreateUserCommand cmd) {
        log.info("Transaction active: {}", TransactionSynchronizationManager.isActualTransactionActive());

        User user = User.create(
                new UserId(),
                new UserName(cmd.name()),
                new PhoneNumber(cmd.phoneNumber())
        );

        this.userRepository.save(user);
    }
}
