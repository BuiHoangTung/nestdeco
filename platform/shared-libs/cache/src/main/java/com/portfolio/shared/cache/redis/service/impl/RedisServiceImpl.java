package com.portfolio.shared.cache.redis.service.impl;

import com.portfolio.shared.cache.redis.service.RedisService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.Assert;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Optional;
import java.util.Set;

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
    public Boolean setIfAbsent(String key, Object value, Duration ttl) {
        this.validateKey(key);

        return this.redisTemplate.opsForValue()
                .setIfAbsent(key, value, ttl);
    }

    @Override
    public <T> Optional<T> get(String key, Class<T> target) {
//        this.validateKey(key);
//        Assert.notNull(target, "Target type must not be null");

        Object value = this.redisTemplate.opsForValue().get(key);

        if(value == null) return Optional.empty();

        return Optional.of(MAPPER.convertValue(value, target));
    }

    @Override
    public <T> Optional<T> get(String key, TypeReference<T> target) {
//        this.validateKey(key);
//        Assert.notNull(target, "Target type must not be null");

        Object value = this.redisTemplate.opsForValue().get(key);
        if(value == null) return Optional.empty();

        return Optional.of(MAPPER.convertValue(value, target));
    }

    @Override
    public Long setAdd(String key, Object... values) {
        this.validateKey(key);

        return this.redisTemplate.opsForSet().add(key, values);
    }

    @Override
    public Boolean setIsMember(String key, Object value) {
        return this.redisTemplate.opsForSet().isMember(key, value);
    }

    @Override
    public <T> Optional<T> setMembers(String key, TypeReference<T> target) {
//        this.validateKey(key);
//        Assert.notNull(target, "Target type must not be null");

        Set<Object> value = this.redisTemplate.opsForSet().members(key);

        if(value == null || value.isEmpty()) return Optional.empty();

        return Optional.of(MAPPER.convertValue(value, target));
    }

    @Override
    public Boolean expire(String key, Duration timeout) {
//        this.validateKey(key);
        return this.redisTemplate.expire(key, timeout);
    }

    @Override
    public Boolean delete(String key) {
        return this.redisTemplate.delete(key);
    }

    private void validateKey(String key) {
        Assert.hasText(key, "Redis key must not be empty.");
    }
}
