package com.netzlin.qualifiqi.api.controller;

import com.netzlin.qualifiqi.api.model.Course;
import com.netzlin.qualifiqi.api.model.CourseRequest;
import com.netzlin.qualifiqi.api.model.User;
import com.netzlin.qualifiqi.api.repository.CourseRepository;
import com.netzlin.qualifiqi.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")

public class CourseController {
  @Autowired
  private CourseRepository courseRepository;
  @Autowired
  private UserRepository usersRepository;
  @GetMapping
  public List<Course> getAllCourses() {
    return courseRepository.findAll();
  }

  @PostMapping
  public Course createCourse(@RequestBody CourseRequest request) {
    if (request.getUserId() == null) {
      return null;
    }

    User user = usersRepository.findById(request.getUserId()).orElse(null);
    if (user == null) {
      return null;
    }

    Course course = new Course();
    course.setTitle(request.getTitle());
    course.setDescription(request.getDescription());
    course.setStartDate(request.getStartDate());
    course.setEndDate(request.getEndDate());
    course.setThumbnail(request.getThumbnail());
    course.setAddress(request.getAddress());
    course.setCity(request.getCity());
    course.setState(request.getState());
    course.setOnline(request.isOnline());
    course.setLink(request.getLink());
    course.setUser(user);

    return courseRepository.save(course);
  }

  @PutMapping("/{id}")
  public Course updateCourse(@PathVariable Long id, @RequestBody Course updatedCourse) {
    return courseRepository.findById(id)
        .map(existing -> {
          existing.setTitle(updatedCourse.getTitle());
          existing.setDescription(updatedCourse.getDescription());
          existing.setStartDate(updatedCourse.getStartDate());
          existing.setEndDate(updatedCourse.getEndDate());
          existing.setThumbnail(updatedCourse.getThumbnail());
          existing.setAddress(updatedCourse.getAddress());
          existing.setCity(updatedCourse.getCity());
          existing.setState(updatedCourse.getState());
          existing.setOnline(updatedCourse.isOnline());
          existing.setLink(updatedCourse.getLink());
          return courseRepository.save(existing);
        })
        .orElse(null);
  }

  @DeleteMapping("/{id}")
  public void deleteCourse(@PathVariable Long id) {
    courseRepository.deleteById(id);
  }
}