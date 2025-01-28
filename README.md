# Rate Limiter

## Introduction
This repository contains a Java-based rate limiter. The purpose of this project is to design and implement a class `RateLimiter` to allow a maximum of N requests per user in a sliding time window of T seconds.

## Installation
To install the rate limiter, clone the repository and build the project using your preferred Java build tool.

```bash
git clone https://github.com/rapzodo/ratelimiter.git
cd ratelimiter
```

# Add build steps here (e.g., mvn install, gradle build, etc.)

## Usage
The `RateLimiter` class provides a method to limit the number of requests a user can make within a specified time window.

### Example
```java
import com.danilo.ratelimiter.RateLimiter;

public class Main {
    public static void main(String[] args) {
        RateLimiter rateLimiter = new RateLimiter();

        String userId = "user123";

        if (rateLimiter.isAllowed(userId)) {
            System.out.println("Request allowed");
        } else {
            System.out.println("Request denied");
        }
    }
}
```

### RateLimiter Class
The `RateLimiter` class has the following methods:

- `boolean isAllowed(String userId)`: Checks if the user is allowed to make a request. Returns `true` if the request is allowed, otherwise returns `false`.

### Configuration
- `MAX_REQUESTS_ER_USER`: Maximum number of requests per user.
- `MAX_TIME_WINDOW`: Time window in seconds.
- `WAIT_PERIOD`: Wait period in seconds after reaching the maximum number of requests.
