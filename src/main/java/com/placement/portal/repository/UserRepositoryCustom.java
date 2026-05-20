package com.placement.portal.repository;

import com.placement.portal.model.User;
import java.util.Optional;

public interface UserRepositoryCustom {
    Optional<User> findUserByEmail(String email);
}