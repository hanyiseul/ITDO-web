package com.itdo.backend.admin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdminAccountCreateRequest {
    @NotBlank
    @Size(max=50)
    private String username;
    @NotBlank
    @Size(min=8, max=72)
    private String password;
    @NotBlank
    @Size(max=255)
    private String name;
    @NotBlank
    @Size(max=255)
    @Email
    private String email;

    public String getUsername() {
        return username;
    }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }

}
