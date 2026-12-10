package com.netzlin.qualifiqi.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "saved_courses",
    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "course_id"}))
public class SavedCourse {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long savedCourseId;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  @JsonIgnore
  private User user;

  @ManyToOne
  @JoinColumn(name = "course_id", nullable = false)
  private Course course;

  public SavedCourse() {}

  public SavedCourse(User user, Course course) {
    this.user = user;
    this.course = course;
  }

  public Long getSavedCourseId() { return savedCourseId; }
  public void setSavedCourseId(Long savedCourseId) { this.savedCourseId = savedCourseId; }

  public User getUser() { return user; }
  public void setUser(User user) { this.user = user; }

  public Course getCourse() { return course; }
  public void setCourse(Course course) { this.course = course; }
}