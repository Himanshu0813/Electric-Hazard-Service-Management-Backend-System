package com.raj.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RedisGeoRepository {

    @Autowired
    private StringRedisTemplate redisTemplate;

    // =========================
    // SAVE LOCATION ONLY
    // =========================
    public void saveElectricianLocation(
            Long electricianId,
            Double latitude,
            Double longitude) {

        redisTemplate.opsForGeo().add(
                RedisKeyConstants.ELECTRICIAN_LOCATION,
                new Point(longitude, latitude),
                electricianId.toString()
        );

        // ONLY last seen here (NO STATUS HERE)
        redisTemplate.opsForHash().put(
                "electrician:" + electricianId,
                "lastSeen",
                String.valueOf(System.currentTimeMillis())
        );

        System.out.println("GEO SAVED: " + electricianId);
    }

    // =========================
    // CUSTOMER LOCATION
    // =========================
    public void saveCustomerLocation(
            Long customerId,
            Double latitude,
            Double longitude) {

        redisTemplate.opsForGeo().add(
                RedisKeyConstants.CUSTOMER_LOCATION,
                new Point(longitude, latitude),
                customerId.toString()
        );

        redisTemplate.opsForValue().set(
                "customer:lastseen:" + customerId,
                String.valueOf(System.currentTimeMillis())
        );
    }
}