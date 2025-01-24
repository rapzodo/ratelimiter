package test;

import com.danilo.ratelimiter.RateLimiter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RateLimiterTest {

    @Test
    void isAllowed() {
        RateLimiter rateLimiter = new RateLimiter();
        Assertions.assertTrue(rateLimiter.isAllowed("user1"));
    }

    @Test
    void isNotAllowed() {
        RateLimiter rateLimiter = new RateLimiter();
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");

        Assertions.assertFalse(rateLimiter.isAllowed("user1"));
    }

    @Test
    void isAllowedAfterTimeWindow() throws InterruptedException {
        RateLimiter rateLimiter = new RateLimiter();
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        Thread.sleep(6000);
        Assertions.assertTrue(rateLimiter.isAllowed("user1"));
    }

    @Test
    void isNotAllowedIfRetryBeforeWaitPeriod() {
        RateLimiter rateLimiter = new RateLimiter();
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        //denied
        rateLimiter.isAllowed("user1");

        Assertions.assertFalse(rateLimiter.isAllowed("user1"));
    }

    @Test
    void isAllowedAfterRetryPeriod() throws InterruptedException {
        RateLimiter rateLimiter = new RateLimiter();
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        rateLimiter.isAllowed("user1");
        //denied
        rateLimiter.isAllowed("user1");
        Thread.sleep(6000);
        Assertions.assertTrue(rateLimiter.isAllowed("user1"));
    }
}