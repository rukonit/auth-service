package com.rukon.auth_service.repositories;

import com.rukon.auth_service.entities.RefreshToken;
import org.springframework.data.repository.CrudRepository;

public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Integer> {
     RefreshToken findByToken(String token);
}
