package com.springboot.usermanagement.repository;

import com.springboot.usermanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository-no need to right
public interface UserRepository extends JpaRepository<User,Long> {
}
