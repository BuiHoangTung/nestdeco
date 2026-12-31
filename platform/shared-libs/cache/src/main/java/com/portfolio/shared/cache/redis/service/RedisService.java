package com.portfolio.shared.cache.redis.service;

//import com.fasterxml.jackson.core.type.TypeReference;

import tools.jackson.core.type.TypeReference;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public interface RedisService {
    void set(String key, Object value, Duration ttl);
    Boolean setIfAbsent(String key, Object value, Duration ttl);

    <T> Optional<T> get(String key, Class<T> target);
    <T> Optional<T> get(String key, TypeReference<T> target);

    Long setAdd(String key, Object... values);
    Boolean setIsMember(String key, Object value);
    <T> Optional<T> setMembers(String key, TypeReference<T> target);

    Boolean expire(String key, Duration timeout);
    Boolean delete(String key);
}
