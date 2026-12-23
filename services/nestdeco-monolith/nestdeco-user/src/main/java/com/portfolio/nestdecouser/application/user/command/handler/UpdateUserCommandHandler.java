package com.portfolio.nestdecouser.application.user.command.handler;

import com.portfolio.nestdecouser.application.user.command.UpdateUserCommand;
import com.portfolio.nestdecouser.domain.model.user.UserRepository;
import com.portfolio.shared.core.dddabstraction.application.UseCase;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;

@UseCase
@AllArgsConstructor
class UpdateUserCommandHandler {
    private final UserRepository userRepository;

    @CommandHandler
    public void handle(UpdateUserCommand cmd) {

    }
}
