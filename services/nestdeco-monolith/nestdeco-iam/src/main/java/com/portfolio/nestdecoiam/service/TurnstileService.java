package com.portfolio.nestdecoiam.service;

import com.portfolio.nestdecoiam.dto.response.TurnstileResponse;

public interface TurnstileService {
    TurnstileResponse validateToken(String token, String remoteip);
}
