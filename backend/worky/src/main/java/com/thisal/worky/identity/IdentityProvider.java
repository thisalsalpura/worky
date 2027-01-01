package com.thisal.worky.identity;

public interface IdentityProvider {
    void register(String email, String rawPassword);
}