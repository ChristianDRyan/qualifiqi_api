package com.netzlin.qualifiqi.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "courses")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Course {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long courseId;

  @Column(nullable = false)
  private String title;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String description;

  private String startDate;
  private String endDate;

  private String thumbnail;

  private Boolean isOnline;
  private String link;

  private String address;
  private String city;
  private String state;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  @JsonIgnore
  private User user;

  public Course() {}

  public Course(Long courseId, String title, String description, String startDate, String endDate, String thumbnail, Boolean isOnline, String link, String address, String city, String state, User user) {
    this.courseId = courseId;
    this.title = title;
    this.description = description;
    this.startDate = startDate;
    this.endDate = endDate;
    this.thumbnail = thumbnail;
    this.isOnline = isOnline;
    this.link = link;
    this.address = address;
    this.city = city;
    this.state = state;
    this.user = user;
  }

  public Long getCourseId() {
    return courseId;
  }
  public void setCourseId(Long courseId) {
    this.courseId = courseId;
  }

  public String getTitle() {
    return title;
  }
  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }
  public void setDescription(String description) {
    this.description = description;
  }

  public String getStartDate() {
    return startDate;
  }
  public void setStartDate(String startDate) {
    this.startDate = startDate;
  }

  public String getEndDate() {
    return endDate;
  }
  public void setEndDate(String endDate) {
    this.endDate = endDate;
  }

  public String getThumbnail() {
    return thumbnail;
  }
  public void setThumbnail(String thumbnail) {
    this.thumbnail = thumbnail;
  }

  public String getAddress() {
    return address;
  }
  public void setAddress(String address) {
    this.address = address;
  }

  public String getCity() {
    return city;
  }
  public void setCity(String city) {
    this.city = city;
  }

  public String getState() {
    return state;
  }
  public void setState(String state) {
    this.state = state;
  }

  public User getUser() {
    return user;
  }
  public void setUser(User user) {
    this.user = user;
  }

  @JsonProperty("userId")
  public Long getUserId() {
    return user != null ? user.getId() : null;
  }

  public Boolean getIsOnline() {
    return isOnline;
  }
  public void setIsOnline(Boolean isOnline) {
    this.isOnline = isOnline;
  }

  public Boolean isOnline() {
    return isOnline;
  }
  public void setOnline(Boolean online) {
    this.isOnline = online;
  }

  public String getLink() {
    return link;
  }
  public void setLink(String link) {
    this.link = link;
  }
}