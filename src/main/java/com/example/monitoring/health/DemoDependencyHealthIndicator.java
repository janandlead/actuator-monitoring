package com.example.monitoring.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("demoDependency")
public class DemoDependencyHealthIndicator implements HealthIndicator {

    private final boolean available;

    public DemoDependencyHealthIndicator(
            @Value("${demo.dependency.available:true}") boolean available) {
        this.available = available;
    }

    @Override
    public Health health() {
        if (available) {
            return Health.up()
                    .withDetail("dependency", "available")
                    .build();
        }

        return Health.down()
                .withDetail("dependency", "unavailable")
                .build();
    }
}
