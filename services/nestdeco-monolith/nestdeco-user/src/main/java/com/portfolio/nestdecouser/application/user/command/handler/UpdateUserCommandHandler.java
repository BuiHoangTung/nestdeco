package com.portfolio.nestdecouser.application.user.command.handler;

import com.portfolio.nestdecouser.application.user.command.UpdateUserCommand;
import com.portfolio.nestdecouser.application.user.exception.UserApplicationErrorCode;
import com.portfolio.nestdecouser.application.user.exception.UserApplicationException;
import com.portfolio.nestdecouser.domain.model.user.User;
import com.portfolio.nestdecouser.domain.model.user.UserRepository;
import com.portfolio.shared.core.dddabstraction.application.UseCase;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;

import java.util.Optional;

@UseCase
@AllArgsConstructor
class UpdateUserCommandHandler {
    private final UserRepository userRepository;

    @CommandHandler
    public void handle(UpdateUserCommand cmd) {
        User user = this.userRepository.findById(cmd.userId())
                .orElseThrow(() -> new UserApplicationException(UserApplicationErrorCode.USER_NOT_FOUND));

        user.update(
                cmd.name(),
                cmd.gender(),
                cmd.dob(),
                cmd.avatarKey()
        );

        this.userRepository.save(user);
    }
}
