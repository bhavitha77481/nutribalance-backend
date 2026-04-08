package com.klef.fsad.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.sdp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}