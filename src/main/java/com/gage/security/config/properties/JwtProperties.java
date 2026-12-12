package com.gage.security.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jwt")
public record JwtProperties(
        Secret secret,
        Time time
) {

    public record Secret(String key) {}

    public record Time(long expiration) {}
}
