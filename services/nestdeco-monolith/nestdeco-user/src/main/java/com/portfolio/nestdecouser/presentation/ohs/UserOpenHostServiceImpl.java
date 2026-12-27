package com.portfolio.nestdecouser.presentation.ohs;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.userinprocesscontract.ohs.UserOpenHostService;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@AllArgsConstructor
public class UserOpenHostServiceImpl implements UserOpenHostService {
    private final CommandGateway commandGateway;

    @Override
    public void createNewUser(UUID userId) {
        this.commandGateway.sendAndWait(new CreateUserCommand(userId));
    }
}
