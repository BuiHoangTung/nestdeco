package com.portfolio.shared.cache.redis.service;

//import com.fasterxml.jackson.core.type.TypeReference;

import tools.jackson.core.type.TypeReference;

import java.time.Duration;
import java.util.Optional;

public interface RedisService {
    void set(String key, Object value, Duration ttl);

    boolean setIfAbsent(String key, Object value, Duration ttl);

    <T> Optional<T> get(String key, Class<T> target);
    <T> Optional<T> get(String key, TypeReference<T> target);

    boolean delete(String key);
    boolean exists(String key);
}
