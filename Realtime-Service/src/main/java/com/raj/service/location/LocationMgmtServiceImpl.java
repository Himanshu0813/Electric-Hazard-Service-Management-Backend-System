package com.raj.service.location;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.request.LocationUpdateRequestDTO;
import com.raj.exception.TrackingException;
import com.raj.kafka.events.LocationUpdateEvent;
import com.raj.kafka.producer.LocationUpdateProducer;
import com.raj.redis.RedisElectricianStateRepository;
import com.raj.redis.RedisGeoRepository;
import com.raj.role.Role;
import com.raj.service.tracking.IRealtimeTrackingService;
import com.raj.util.RedisGeoUtil;
@Service
public class LocationMgmtServiceImpl implements ILocationService {

    @Autowired
    private RedisGeoRepository redisRepo;

    @Autowired
    private RedisElectricianStateRepository stateRepo;

    @Autowired
    private IRealtimeTrackingService trackingService;

    @Autowired
    private LocationUpdateProducer producer;

    @Override
    public void updateLocation(LocationUpdateRequestDTO dto) {

        // ================================
        // DEBUG TRACE
        // ================================
        System.out.println("========== LOCATION UPDATE START ==========");
        System.out.println("DTO RECEIVED: " + dto);

        if (dto.getUserId() == null || dto.getRole() == null) {
            throw new TrackingException("UserId or Role is NULL");
        }

        if (!RedisGeoUtil.isValidCoordinates(dto.getLatitude(), dto.getLongitude())) {
            throw new TrackingException("Invalid coordinates");
        }

        // ================================
        // ELECTRICIAN FLOW (IMPORTANT FIX)
        // ================================
        if (dto.getRole() == Role.ELECTRICIAN) {

            // 1. SAVE GEO LOCATION
            redisRepo.saveElectricianLocation(
                    dto.getUserId(),
                    dto.getLatitude(),
                    dto.getLongitude()
            );

            // 2. MARK AVAILABLE IN REDIS STATE
            stateRepo.setAvailable(dto.getUserId());

            System.out.println("ELECTRICIAN MARKED AVAILABLE: " + dto.getUserId());
        }

        // ================================
        // CUSTOMER FLOW
        // ================================
        else {

            redisRepo.saveCustomerLocation(
                    dto.getUserId(),
                    dto.getLatitude(),
                    dto.getLongitude()
            );
        }

        // ================================
        // REALTIME PUSH
        // ================================
        trackingService.sendLiveLocation(dto);

        // ================================
        // KAFKA EVENT
        // ================================
        LocationUpdateEvent event = new LocationUpdateEvent();
        event.setUserId(dto.getUserId());
        event.setRole(dto.getRole());
        event.setLatitude(dto.getLatitude());
        event.setLongitude(dto.getLongitude());

        producer.sendLocation(event);

        System.out.println("updateLocation CALLED");
        System.out.println(dto.getRole() == Role.ELECTRICIAN
                ? "ELECTRICIAN FLOW"
                : "CUSTOMER FLOW");

        System.out.println("===========================================");
    }
}