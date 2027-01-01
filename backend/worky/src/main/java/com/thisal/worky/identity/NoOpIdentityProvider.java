package com.thisal.worky.identity;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class NoOpIdentityProvider implements IdentityProvider {
    @Override
    public void register(String email, String rawPassword) {
        log.warn("No Identity Provider Configured! Credentials were not Stored.");
    }
}