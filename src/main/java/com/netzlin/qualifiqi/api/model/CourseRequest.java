package com.netzlin.qualifiqi.api.model;

public class CourseRequest {

  private String title;
  private String description;
  private String startDate;
  private String endDate;
  private String thumbnail;
  private String address;
  private String city;
  private String state;
  private boolean isOnline;
  private String link;
  private Long userId;

  public CourseRequest() {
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

  public boolean isOnline() {
    return isOnline;
  }
  public void setOnline(boolean isOnline) {
    this.isOnline = isOnline;
  }

  public String getLink() {
    return link;
  }
  public void setLink(String link) {
    this.link = link;
  }

  public Long getUserId() {
    return userId;
  }
  public void setUserId(Long userId) {
    this.userId = userId;
  }

  public void setIsOnline(Boolean isOnline) {
    this.isOnline = isOnline != null && isOnline;
  }
}