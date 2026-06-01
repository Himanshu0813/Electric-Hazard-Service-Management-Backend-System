package com.raj.service.search;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResult;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.raj.dto.response.NearbyElectricianResponseDTO;
import com.raj.exception.TrackingException;
import com.raj.redis.RedisKeyConstants;
import com.raj.util.RedisGeoUtil;

@Service
public class NearbySearchMgmtServiceImpl
        implements INearbySearchService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public List<NearbyElectricianResponseDTO>
    findNearbyElectricians(

            Double latitude,

            Double longitude,

            Double radius) {

        // =====================================
        // VALIDATE COORDINATES
        // =====================================

        if(!RedisGeoUtil.isValidCoordinates(
                latitude,
                longitude)) {

            throw new TrackingException(
                    "Invalid search coordinates");
        }

        // =====================================
        // CREATE GEO SEARCH AREA
        // =====================================

        Circle area =
                new Circle(

                        new Point(
                                longitude,
                                latitude),

                        new Distance(radius));

        // =====================================
        // REDIS GEOSEARCH
        // =====================================

        GeoResults<RedisGeoCommands.GeoLocation<String>> results =
                redisTemplate.opsForGeo()
                        .radius(
                                RedisKeyConstants.ELECTRICIAN_LOCATION,
                                area,
                                RedisGeoCommands.GeoRadiusCommandArgs
                                        .newGeoRadiusArgs()
                                        .includeCoordinates()
                                        .includeDistance()
                        );

        List<NearbyElectricianResponseDTO>
                responseList =
                new ArrayList<>();

        if(results == null) {
            return responseList;
        }

        // =====================================
        // MAP RESULTS
        // =====================================

        for (GeoResult<RedisGeoCommands
                .GeoLocation<String>> result
                : results) {

            NearbyElectricianResponseDTO dto =
                    new NearbyElectricianResponseDTO();

            dto.setElectricianId(

                    Long.parseLong(

                            result.getContent()
                            .getName()));

            dto.setLatitude(

                    result.getContent()
                    .getPoint()
                    .getY());

            dto.setLongitude(

                    result.getContent()
                    .getPoint()
                    .getX());

            dto.setDistance(

                    result.getDistance()
                    .getValue());

            responseList.add(dto);
        }

        return responseList;
    }
}