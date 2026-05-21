package com.rukon.auth_service.repositories;

import com.rukon.auth_service.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserInfo, Long> {
     UserInfo findByUsername(String username);
}
