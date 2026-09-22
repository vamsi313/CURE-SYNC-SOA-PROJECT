package com.curesync.auth.dto;

import com.curesync.auth.entity.Role;

public class TokenValidateResponse {
    private boolean valid;
    private String email;
    private Role role;
    private Long userId;

    public TokenValidateResponse() {
    }

    public TokenValidateResponse(boolean valid, String email, Role role, Long userId) {
        this.valid = valid;
        this.email = email;
        this.role = role;
        this.userId = userId;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public static TokenValidateResponseBuilder builder() {
        return new TokenValidateResponseBuilder();
    }

    public static class TokenValidateResponseBuilder {
        private boolean valid;
        private String email;
        private Role role;
        private Long userId;

        public TokenValidateResponseBuilder valid(boolean valid) {
            this.valid = valid;
            return this;
        }

        public TokenValidateResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        public TokenValidateResponseBuilder role(Role role) {
            this.role = role;
            return this;
        }

        public TokenValidateResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public TokenValidateResponse build() {
            return new TokenValidateResponse(valid, email, role, userId);
        }
    }
}
