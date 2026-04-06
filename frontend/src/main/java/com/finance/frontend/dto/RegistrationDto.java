package com.finance.frontend.dto;

public class RegistrationDto {
    private String username;
    private String password;

    public RegistrationDto() {}

    public RegistrationDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static RegistrationDtoBuilder builder() {
        return new RegistrationDtoBuilder();
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public static class RegistrationDtoBuilder {
        private String username;
        private String password;

        public RegistrationDtoBuilder username(String username) { this.username = username; return this; }
        public RegistrationDtoBuilder password(String password) { this.password = password; return this; }
        public RegistrationDto build() {
            return new RegistrationDto(username, password);
        }
    }
}
