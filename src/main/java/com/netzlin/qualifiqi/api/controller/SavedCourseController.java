package com.netzlin.qualifiqi.api.controller;

import com.netzlin.qualifiqi.api.model.SavedCourse;
import com.netzlin.qualifiqi.api.model.SavedCourseRequest;
import com.netzlin.qualifiqi.api.model.User;
import com.netzlin.qualifiqi.api.model.Course;
import com.netzlin.qualifiqi.api.repository.SavedCourseRepository;
import com.netzlin.qualifiqi.api.repository.CourseRepository;
import com.netzlin.qualifiqi.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/saved-courses")
public class SavedCourseController {

  @Autowired
  private SavedCourseRepository savedCourseRepository;

  @Autowired
  private UserRepository usersRepository;

  @Autowired
  private CourseRepository courseRepository;

  @GetMapping("/user/{userId}")
  public List<Long> getSavedCourseIds(@PathVariable Long userId) {
    return savedCourseRepository.findByUserUserId(userId).stream()
        .map(sc -> sc.getCourse().getCourseId())
        .toList();
  }

  @GetMapping("/user/{userId}/cursos")
  public List<SavedCourse> getSavedCoursesByUser(@PathVariable Long userId) {
    return savedCourseRepository.findByUserUserId(userId);
  }

  @PostMapping
  public ResponseEntity<?> saveCourse(@RequestBody SavedCourseRequest request) {
    if (request.getUserId() == null || request.getCourseId() == null) {
      return ResponseEntity.badRequest().body(Map.of("error", "Informe userId e courseId"));
    }

    if (savedCourseRepository
        .findByUserUserIdAndCourseCourseId(request.getUserId(), request.getCourseId())
        .isPresent()) {
      return conflito();
    }

    User user = usersRepository.findById(request.getUserId()).orElse(null);
    Course course = courseRepository.findById(request.getCourseId()).orElse(null);
    if (user == null || course == null) {
      return ResponseEntity.badRequest().body(Map.of("error", "Usuário ou curso não existe"));
    }

    SavedCourse savedCourse = new SavedCourse();
    savedCourse.setUser(user);
    savedCourse.setCourse(course);

    try {
      return ResponseEntity.ok(savedCourseRepository.saveAndFlush(savedCourse));
    } catch (DataIntegrityViolationException e) {
      return conflito();
    }
  }

  @DeleteMapping("/{id}")
  public void deleteSavedCourse(@PathVariable Long id) {
    savedCourseRepository.deleteById(id);
  }

  private ResponseEntity<Map<String, String>> conflito() {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(Map.of("error", "Este curso já está nos seus salvos"));
  }
}