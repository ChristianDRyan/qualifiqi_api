package com.netzlin.qualifiqi.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long userId;

  @Column(nullable = false)
  private String userName;

  @Column(nullable = false, unique = true)
  private String userEmail;

  @Column(nullable = false)
  @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
  private String userPassword;

  public User() {
  }

  public User(String name, String email, String password) {
    this.userName = name;
    this.userEmail = email;
    this.userPassword = password;
  }

  public Long getId() {
    return userId;
  }

  public void setId(Long userId) {
    this.userId = userId;
  }

  public String getPassword() {
    return userPassword;
  }
  public void setPassword(String userPassword) {
    this.userPassword = userPassword;
  }

  public String getEmail() {
    return userEmail;
  }
  public void setEmail(String userEmail) {
    this.userEmail = userEmail;
  }

  public String getName() {
    return userName;
  }
  public void setName(String userName) {
    this.userName = userName;
  }
}
