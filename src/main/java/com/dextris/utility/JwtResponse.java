package com.dextris.utility;

public class JwtResponse {
    private String userName;
    private String role;
    private String token;

    public JwtResponse(String userName, String role, String token) {
        this.userName = userName;
        this.role = role;
        this.token = token;
    }

    public String getUserName() { return userName; }
    public String getRole() { return role; }
    public String getToken() { return token; }
}
