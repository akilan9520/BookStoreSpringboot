package com.example.Course.Registration.System.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Data
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    private String password;

    private String role = "ROLE_USER";

    public String getUsername() {
        return  username;
    }

    public String getPassword() {
        return  password;
    }

    public void setPassword(String encode) {
        this.password = encode;
    }

    // getters & setters
}
