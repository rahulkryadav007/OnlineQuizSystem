package com.quizsystem.repository;

import com.quizsystem.model.Result;
import com.quizsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByUserOrderByCompletedAtDesc(User user);

    Optional<Result> findBySessionId(String sessionId);

    Optional<Result> findByUserAndSessionId(User user, String sessionId);
}
