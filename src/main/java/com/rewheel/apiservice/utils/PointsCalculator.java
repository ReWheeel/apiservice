package com.rewheel.apiservice.utils;

import com.rewheel.apiservice.dto.GeoPointDTO;
import com.rewheel.apiservice.enums.TypePlan;

import java.math.BigInteger;
import java.util.List;

/** Points and distance are calculated on the server, never taken from the client. */
public final class PointsCalculator {

    private static final double EARTH_RADIUS_KM = 6371.0;
    private static final double MIN_DISTANCE_KM = 0.1;
    private static final int POINTS_PER_KM = 10;
    private static final int POINTS_PER_MINUTE = 2;

    private PointsCalculator() {
    }

    public static double distanceKm(List<GeoPointDTO> points) {
        double total = 0;
        for (int i = 1; i < points.size(); i++) {
            total += haversine(points.get(i - 1), points.get(i));
        }
        return total;
    }

    public static BigInteger pointsFor(double distanceKm, double minutes, TypePlan plan) {
        if (distanceKm < MIN_DISTANCE_KM) {
            return BigInteger.ZERO;
        }
        long points = (long) (distanceKm * POINTS_PER_KM) + (long) minutes * POINTS_PER_MINUTE;
        return BigInteger.valueOf(plan == null || plan == TypePlan.BASIC ? points : points * 2);
    }

    private static double haversine(GeoPointDTO a, GeoPointDTO b) {
        double latA = Math.toRadians(a.getLatitude());
        double latB = Math.toRadians(b.getLatitude());
        double dLat = latB - latA;
        double dLon = Math.toRadians(b.getLongitude() - a.getLongitude());
        double h = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(latA) * Math.cos(latB) * Math.pow(Math.sin(dLon / 2), 2);
        return 2 * EARTH_RADIUS_KM * Math.asin(Math.min(1, Math.sqrt(h)));
    }
}
