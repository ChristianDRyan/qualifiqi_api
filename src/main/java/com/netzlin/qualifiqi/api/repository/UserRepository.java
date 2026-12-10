package com.netzlin.qualifiqi.api.repository;

import com.netzlin.qualifiqi.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  User findByUserEmail(String email);
}
