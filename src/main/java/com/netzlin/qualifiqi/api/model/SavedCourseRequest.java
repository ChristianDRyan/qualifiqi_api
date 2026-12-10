package com.netzlin.qualifiqi.api.model;

public class SavedCourseRequest {

  private Long userId;
  private Long courseId;

  public SavedCourseRequest() {}

  public Long getUserId() { return userId; }
  public void setUserId(Long userId) { this.userId = userId; }

  public Long getCourseId() { return courseId; }
  public void setCourseId(Long courseId) { this.courseId = courseId; }
}