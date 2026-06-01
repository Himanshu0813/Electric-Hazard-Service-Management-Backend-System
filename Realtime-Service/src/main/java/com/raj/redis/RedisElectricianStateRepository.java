package com.raj.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RedisElectricianStateRepository {

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final String KEY_PREFIX = "electrician:";

    // =========================
    // SET AVAILABLE
    // =========================
    public void setAvailable(Long id) {
        redisTemplate.opsForHash().put(KEY_PREFIX + id, "status", "AVAILABLE");
    }

    // =========================
    // SET BUSY
    // =========================
    public void setBusy(Long id) {
        redisTemplate.opsForHash().put(KEY_PREFIX + id, "status", "BUSY");
    }

    // =========================
    // GET STATUS
    // =========================
    public String getStatus(Long id) {
        Object status = redisTemplate.opsForHash()
                .get(KEY_PREFIX + id, "status");

        return status == null ? null : status.toString();
    }

    // =========================
    // ATOMIC LOCK (CRITICAL)
    // =========================
    public boolean lock(Long id) {

        return Boolean.TRUE.equals(
                redisTemplate.opsForValue()
                        .setIfAbsent(
                                "lock:electrician:" + id,
                                "LOCK",
                                java.time.Duration.ofSeconds(30)
                        )
        );
    }

    // =========================
    // UNLOCK
    // =========================
    public void unlock(Long id) {
        redisTemplate.delete("lock:electrician:" + id);
    }
}