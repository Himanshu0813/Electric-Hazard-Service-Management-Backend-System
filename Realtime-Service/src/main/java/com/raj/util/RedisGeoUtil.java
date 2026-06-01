package com.raj.util;

import java.util.List;

import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands.GeoLocation;

public class RedisGeoUtil {

    private RedisGeoUtil() {

    }

    // =========================================
    // CREATE REDIS GEO POINT
    // =========================================

    public static Point createPoint(
            Double latitude,
            Double longitude) {

        return new Point(
                longitude,
                latitude);
    }

    // =========================================
    // VALIDATE LATITUDE
    // =========================================

    public static boolean isValidLatitude(
            Double latitude) {

        return latitude != null
                && latitude >= -90
                && latitude <= 90;
    }

    // =========================================
    // VALIDATE LONGITUDE
    // =========================================

    public static boolean isValidLongitude(
            Double longitude) {

        return longitude != null
                && longitude >= -180
                && longitude <= 180;
    }

    // =========================================
    // VALIDATE COORDINATES
    // =========================================

    public static boolean isValidCoordinates(
            Double latitude,
            Double longitude) {

        return isValidLatitude(latitude)
                && isValidLongitude(longitude);
    }

    // =========================================
    // CHECK EMPTY GEO RESULT
    // =========================================

    public static boolean isEmptyResult(
            List<GeoLocation<String>> locations) {

        return locations == null
                || locations.isEmpty();
    }

    // =========================================
    // FORMAT LOCATION
    // =========================================

    public static String formatLocation(
            Double latitude,
            Double longitude) {

        return latitude + "," + longitude;
    }
}