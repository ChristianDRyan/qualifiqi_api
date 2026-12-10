package com.netzlin.qualifiqi.api.repository;

import com.netzlin.qualifiqi.api.model.SavedCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SavedCourseRepository extends JpaRepository<SavedCourse, Long> {
  Optional<SavedCourse> findByUserUserIdAndCourseCourseId(Long userId, Long courseId);
  List<SavedCourse> findByUserUserId(Long userId);
}