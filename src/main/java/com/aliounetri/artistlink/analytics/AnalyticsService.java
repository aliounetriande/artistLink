package com.aliounetri.artistlink.analytics;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final RedisTemplate<String, String> redisTemplate;

    private String buildKey(Long linkId) {
        return "link:clicks:" + linkId;
    }

    public void incrementClick(Long linkId) {
        redisTemplate.opsForValue().increment(buildKey(linkId));
    }

    public long getClickCount(Long linkId) {
        String value = redisTemplate.opsForValue().get(buildKey(linkId));
        return value == null ? 0L : Long.parseLong(value);
    }

    public void deleteClickCount(Long linkId) {
        redisTemplate.delete(buildKey(linkId));
    }
}
