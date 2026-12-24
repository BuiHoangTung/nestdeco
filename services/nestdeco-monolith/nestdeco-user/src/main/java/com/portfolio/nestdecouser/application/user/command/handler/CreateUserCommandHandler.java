package com.portfolio.nestdecouser.application.user.command.handler;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.nestdecouser.domain.model.user.User;
import com.portfolio.nestdecouser.domain.model.user.UserId;
import com.portfolio.nestdecouser.domain.model.user.UserRepository;
import com.portfolio.shared.core.dddabstraction.application.UseCase;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;

@UseCase
@AllArgsConstructor
class CreateUserCommandHandler {
    private final UserRepository userRepository;

    @CommandHandler
    public void handle(CreateUserCommand cmd) {
        User user = User.create(new UserId(cmd.userId()));

        this.userRepository.save(user);
    }
}
