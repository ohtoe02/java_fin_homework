package com.finance.frontend.dto;

public class UserDto {
    private Long id;
    private String username;
    private Role role;
    private boolean active;

    public UserDto() {}

    public UserDto(Long id, String username, Role role, boolean active) {
        this.id = id;
        this.username = username;
        this.role = role;
        this.active = active;
    }

    public static UserDtoBuilder builder() {
        return new UserDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public static class UserDtoBuilder {
        private Long id;
        private String username;
        private Role role;
        private boolean active;

        public UserDtoBuilder id(Long id) { this.id = id; return this; }
        public UserDtoBuilder username(String username) { this.username = username; return this; }
        public UserDtoBuilder role(Role role) { this.role = role; return this; }
        public UserDtoBuilder active(boolean active) { this.active = active; return this; }
        public UserDto build() {
            return new UserDto(id, username, role, active);
        }
    }
}
