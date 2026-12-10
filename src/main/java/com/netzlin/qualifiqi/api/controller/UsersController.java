package com.netzlin.qualifiqi.api.controller;

import com.netzlin.qualifiqi.api.model.Course;
import com.netzlin.qualifiqi.api.model.SavedCourse;
import com.netzlin.qualifiqi.api.model.User;
import com.netzlin.qualifiqi.api.repository.CourseRepository;
import com.netzlin.qualifiqi.api.repository.SavedCourseRepository;
import com.netzlin.qualifiqi.api.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UsersController {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private CourseRepository courseRepository;

  @Autowired
  private SavedCourseRepository savedCourseRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @GetMapping
  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  @PostMapping
  public User createUser(@RequestBody User newUser) {
    newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
    return userRepository.save(newUser);
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody User loginData) {
    User user = userRepository.findByUserEmail(loginData.getEmail());
    if (user == null) {
      return erro();
    }

    String stored = user.getPassword();
    String typed = loginData.getPassword();
    boolean ok;

    if (stored != null && stored.startsWith("$2")) {
      ok = passwordEncoder.matches(typed, stored);
    } else {
      ok = stored != null && stored.equals(typed);
      if (ok) {
        user.setPassword(passwordEncoder.encode(typed));
        userRepository.save(user);
      }
    }

    if (!ok) {
      return erro();
    }
    return ResponseEntity.ok(user);
  }

  @PutMapping("/{id}")
  public User updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
    return userRepository.findById(id)
        .map(existing -> {
          existing.setName(updatedUser.getName());
          existing.setEmail(updatedUser.getEmail());
          existing.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
          return userRepository.save(existing);
        })
        .orElse(null);
  }

  @DeleteMapping("/{id}")
  @Transactional
  public void deleteUser(@PathVariable Long id) {
    List<Course> meusCursos = courseRepository.findAll().stream()
        .filter(c -> id.equals(c.getUserId()))
        .toList();
    Set<Long> idsMeusCursos = meusCursos.stream()
        .map(Course::getCourseId)
        .collect(Collectors.toSet());

    List<SavedCourse> salvosDosMeusCursos = savedCourseRepository.findAll().stream()
        .filter(sc -> sc.getCourse() != null && idsMeusCursos.contains(sc.getCourse().getCourseId()))
        .toList();
    savedCourseRepository.deleteAll(salvosDosMeusCursos);

    courseRepository.deleteAll(meusCursos);

    savedCourseRepository.deleteAll(savedCourseRepository.findByUserUserId(id));

    userRepository.deleteById(id);
  }

  private ResponseEntity<Map<String, String>> erro() {
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
        .body(Map.of("error", "Email ou senha incorretos"));
  }
}