package com.gamingcafe.gamingcafe.Repos;

import com.gamingcafe.gamingcafe.entites.AccountEntites;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepo extends JpaRepository<AccountEntites, Long> {
    Optional<AccountEntites> findByusername(String username);
}
