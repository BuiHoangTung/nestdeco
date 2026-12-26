package com.portfolio.nestdecouser.application.user.query.handler;

import com.portfolio.nestdecouser.application.user.exception.UserApplicationErrorCode;
import com.portfolio.nestdecouser.application.user.exception.UserApplicationException;
import com.portfolio.nestdecouser.application.user.query.FindUserByIdQuery;
import com.portfolio.nestdecouser.application.user.query.result.UserResult;
import com.portfolio.shared.core.dddabstraction.application.UseCase;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;

@UseCase
@AllArgsConstructor
public class FindUserByIdQueryHandler {
    private final UserReader userReader;

    @QueryHandler
    public UserResult handle(FindUserByIdQuery query) {
        return this.userReader.findById(query.userId())
                .orElseThrow(() -> new UserApplicationException(UserApplicationErrorCode.USER_NOT_FOUND));
    }
}
