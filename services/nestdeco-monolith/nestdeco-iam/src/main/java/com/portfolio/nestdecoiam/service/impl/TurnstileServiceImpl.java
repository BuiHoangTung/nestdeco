package com.portfolio.nestdecoiam.service.impl;

import com.portfolio.nestdecoiam.dto.response.TurnstileResponse;
import com.portfolio.nestdecoiam.service.TurnstileService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
class TurnstileServiceImpl implements TurnstileService {
    private static final String SITEVERIFY_URL = "https://challenges.cloudflare.com";
    private final String secretKey = "your-secret-key";

    private final RestClient restClient = RestClient.create(SITEVERIFY_URL);

    @Override
    public TurnstileResponse validateToken(String token, String remoteip) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();

        params.add("secret", secretKey);
        params.add("response", token);
        if (remoteip != null) {
            params.add("remoteip", remoteip);
        }

        try {
            ResponseEntity<TurnstileResponse> response = restClient.post()
                    .uri("/turnstile/v0/siteverify")
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(params)
                    .retrieve()
                    .toEntity(TurnstileResponse.class);

            return response.getBody();
        } catch (Exception e) {
            TurnstileResponse errorResponse = new TurnstileResponse();
            errorResponse.setSuccess(false);
            errorResponse.setErrorCodes(List.of("internal-error"));
            return errorResponse;
        }
    }
}
