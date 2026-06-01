/*package com.raj.scheduler;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.raj.redis.RedisKeyConstants;

//@Component
public class InactiveElectricianScheduler {

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final long TIMEOUT = 300000;

    @Scheduled(fixedRate = 60000)
    public void removeInactiveElectricians() {

        Set<String> electricianIds =

                redisTemplate.opsForSet()
                .members(
                        RedisKeyConstants
                        .ACTIVE_ELECTRICIANS);

        if(electricianIds == null
                || electricianIds.isEmpty()) {

            return;
        }

        long currentTime =
                System.currentTimeMillis();

        for(String electricianId
                : electricianIds) {

            String lastSeen =

                    redisTemplate.opsForValue()
                    .get(
                     "electrician:lastseen:"
                     + electricianId);

            if(lastSeen == null) {
                continue;
            }

            long lastActive =
                    Long.parseLong(lastSeen);

            if(currentTime - lastActive
                    > TIMEOUT) {

                // REMOVE GEO LOCATION

                redisTemplate.opsForGeo()
                .remove(

                        RedisKeyConstants
                        .ELECTRICIAN_LOCATION,

                        electricianId);

                // REMOVE LAST SEEN

                redisTemplate.delete(

                        "electrician:lastseen:"
                        + electricianId);

                // REMOVE ACTIVE SET

                redisTemplate.opsForSet()
                .remove(

                        RedisKeyConstants
                        .ACTIVE_ELECTRICIANS,

                        electricianId);

                System.out.println(

                        "Removed inactive electrician : "
                        + electricianId);
            }
        }
    }
}*/