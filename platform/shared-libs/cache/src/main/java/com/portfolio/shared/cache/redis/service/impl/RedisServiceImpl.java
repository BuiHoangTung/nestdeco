package com.portfolio.shared.cache.redis.service.impl;

//import com.fasterxml.jackson.core.type.TypeReference;
import com.portfolio.shared.cache.redis.service.RedisService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.Assert;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Optional;

public class RedisServiceImpl implements RedisService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public RedisServiceImpl(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void set(String key, Object value, Duration ttl) {
        this.validateKey(key);

        this.redisTemplate.opsForValue().set(key, value, ttl);
    }

    @Override
    public boolean setIfAbsent(String key, Object value, Duration ttl) {
        this.validateKey(key);

        return this.redisTemplate.opsForValue()
                .setIfAbsent(key, value, ttl);
    }

    @Override
    public <T> Optional<T> get(String key, Class<T> target) {
        this.validateKey(key);
        Assert.notNull(target, "Target class can not be null");

        Object value = this.redisTemplate.opsForValue().get(key);

        if(value == null) return Optional.empty();

        return Optional.of(MAPPER.convertValue(value, target));
    }

    @Override
    public <T> Optional<T> get(String key, TypeReference<T> target) {
        this.validateKey(key);
        Assert.notNull(target, "Target class can not be null");



        return Optional.empty();
    }

    @Override
    public boolean delete(String key) {
        return false;
    }

    @Override
    public boolean exists(String key) {
        return false;
    }

    private void validateKey(String key) {
        Assert.hasText(key, "Redis key must not be empty.");
    }
}
