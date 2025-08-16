// com.refly.back.user.repository.UserRepository
package com.refly.back.user.repository;

import com.refly.back.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsById(Long id);
}
