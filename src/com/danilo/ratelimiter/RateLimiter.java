package com.danilo.ratelimiter;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiter {

    private static final Integer MAX_REQUESTS_ER_USER = 5;
    public static final int MAX_TIME_WINDOW = 5;
    public static final int WAIT_PERIOD = 7;
    //    Implement a Rate Limiter
//    Problem Statement:
//    Design and implement a class RateLimiter to allow a maximum of N requests per user in a sliding time window of T seconds.
//
//    Method: boolean isAllowed(String userId)
//    If the user is allowed to make the request, return true. Otherwise, return false.

    private final Map<String, UserLogRecord> userAccessControl = new ConcurrentHashMap<>();


    public boolean isAllowed(String userId) {

        LocalDateTime currentRequest = LocalDateTime.now();
        UserLogRecord userLogRecord = userAccessControl.computeIfAbsent(userId, k -> new UserLogRecord(userId, 1, currentRequest));
        LocalDateTime maxTimeWindow = userLogRecord.lastRequestAt.plusSeconds(MAX_TIME_WINDOW);
        //if the current request is before the max time window, we can check if the user has reached the max number of requests
        if (currentRequest.isBefore(maxTimeWindow) || currentRequest.isAfter(currentRequest.plusSeconds(WAIT_PERIOD))) {
            userAccessControl.put(userId, new UserLogRecord(userId, userLogRecord.numRequest + 1, currentRequest));
            return userLogRecord.numRequest <= MAX_REQUESTS_ER_USER;
        }
        //if denied we should wait for the wait period
        userAccessControl.put(userId, new UserLogRecord(userId, 0, currentRequest));
        return true;
    }

    public record UserLogRecord(String userId, int numRequest, LocalDateTime lastRequestAt) {
    }
}
