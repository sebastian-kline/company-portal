package com.sebastiankline.company_portal.repository;

import com.sebastiankline.company_portal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}
